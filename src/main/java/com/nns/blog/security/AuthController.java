package com.nns.blog.security;

import com.nns.blog.constants.ApiConstants;
import com.nns.blog.constants.Code;
import com.nns.blog.payloads.UserDto;
import com.nns.blog.services.AuthService;
import com.nns.blog.utils.RespHandler;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(ApiConstants.USER_AUTH)
public class AuthController {

//    @Autowired
//    private JwtTokenHelper jwtTokenHelper;

    @Autowired
    private UserDetailsService userDetailsService;
    @Autowired
    private PasswordEncoder passwordEncoder;


    @Autowired
    private AuthService authService;



    /*@PostMapping(ApiConstants.USER_LOGIN)
    public ResponseEntity<Object> createToken(@RequestBody JwtAuthRequest request) {
        this.authenticate(request.getUsername(), request.getPassword());
    }*/

    /*private void authenticate(String username, String password) {

    }*/

    @PostMapping(ApiConstants.USER_LOGIN)
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody JwtAuthRequest loginReq) {

        try {
            return authService.authenticate(loginReq.getUsername(), loginReq.getPassword(), Boolean.TRUE);
        } catch (Exception e) {
            return RespHandler.genResp("Authentication Failed", HttpStatus.UNAUTHORIZED, null, Code.FAILED.getCode());
        }

    }

    @PostMapping(ApiConstants.USER_REGISTER)
    public ResponseEntity<?> registerUser(@Valid @RequestBody UserDto userDto) {
        try {
            return authService.registerNewUser(userDto);
        } catch (Exception e) {
            return RespHandler.genResp("Registration Failed", HttpStatus.UNAUTHORIZED, null, Code.FAILED.getCode());
        }
    }
}
