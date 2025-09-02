package com.nns.blog.security;

import com.nns.blog.entities.User;
import com.nns.blog.exceptions.ResourceNotFoundException;
import com.nns.blog.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailService implements UserDetailsService {

    @Autowired
    private UserRepository userRepo;
    private User user;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        //loading user from db
        User user = userRepo.findByEmail(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User", "Email : " + username, 0));
        this.user=user;
        return user;
    }

    public User loadUserById() {
        //loading user from db
        return this.user;
    }

}
