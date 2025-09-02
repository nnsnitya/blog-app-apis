package com.nns.blog.services.impl;

import com.nns.blog.constants.AppConstants;
import com.nns.blog.constants.Code;
import com.nns.blog.entities.Role;
import com.nns.blog.entities.User;
import com.nns.blog.payloads.UserDto;
import com.nns.blog.repositories.RoleRepository;
import com.nns.blog.repositories.UserRepository;
import com.nns.blog.security.CustomUserDetailService;
import com.nns.blog.security.JwtAuthResponse;
import com.nns.blog.security.JwtUtils;
import com.nns.blog.services.AuthService;
import com.nns.blog.utils.RespHandler;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtils jwtUtils;
    @Autowired
    private UserRepository userRepo;
    @Autowired
    private RoleRepository roleRepo;
    @Autowired
    private PasswordEncoder encoder;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private CustomUserDetailService userDetailService;

    @Override
    public ResponseEntity<Object> authenticate(String username, String userCredential, Boolean forcedLogin) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, userCredential));

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateToken((UserDetails) authentication.getPrincipal());
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        List<String> roles = userDetails.getAuthorities().stream()
                .map(item -> item.getAuthority())
                .collect(Collectors.toList());

        User user = userDetailService.loadUserById();
        //save login history

        JwtAuthResponse jwtAuthResp = JwtAuthResponse.builder()
                .token(jwt)
                .username(userDetails.getUsername())
                .id(user.getId())
                .email(user.getEmail())
                .name(user.getName())
                .roles(roles)
                .build();

        return RespHandler.genResp("Authentication Success", HttpStatus.OK, jwtAuthResp, Code.SUCCESS.getCode());
    }

    @Override
    public ResponseEntity<Object> registerNewUser(UserDto userDto) {
        User user = modelMapper.map(userDto, User.class);

        Optional<User> optionalUser = userRepo.findByEmail(user.getEmail());
        if (optionalUser.isPresent()) {
            return RespHandler.genResp("Error: Username is already Registered!", HttpStatus.IM_USED, null, Code.FAILED.getCode());
        }

        user.setPassword(encoder.encode(user.getPassword()));
        Role role = roleRepo.findById(AppConstants.NORMAL_USER).get();
        user.getRoles().add(role);
//        user.setRoles(user.getRoles().stream().map(r -> modelMapper.map(r, Role.class)).collect(Collectors.toSet()));

        User savedUser = userRepo.save(user);
        UserDto userDto1 = modelMapper.map(savedUser, UserDto.class);

        return RespHandler.genResp("User registered successfully!", HttpStatus.CREATED, userDto1, Code.SUCCESS.getCode());
    }
}
