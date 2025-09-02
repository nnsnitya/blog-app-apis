package com.nns.blog.services;

import com.nns.blog.payloads.UserDto;
import org.springframework.http.ResponseEntity;

public interface AuthService {

    ResponseEntity<Object> authenticate(String username, String userCredential, Boolean forcedLogin);

    ResponseEntity<Object> registerNewUser(UserDto userDto);

}
