package com.nns.blog.controllers;

import com.nns.blog.constants.ApiConstants;
import com.nns.blog.constants.Code;
import com.nns.blog.payloads.UserDto;
import com.nns.blog.services.UserService;
import com.nns.blog.utils.RespHandler;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiConstants.VERSION1+"/users")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/")
    public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto userDto) {
        UserDto createUserDto = this.userService.createUser(userDto);
        return new ResponseEntity<>(createUserDto, HttpStatus.CREATED);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserDto> updateUser(@RequestBody UserDto userDto, @PathVariable("userId") Long uid) {
        UserDto updatedUser = this.userService.updateUser(userDto, uid);
        return ResponseEntity.ok(updatedUser);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{userId}")
    public ResponseEntity<?> deleteUser(@PathVariable Long userId) {
        this.userService.deleteUser(userId);
        return RespHandler.genResp("User deleted Successfully", HttpStatus.OK, null, Code.SUCCESS.getCode());
    }

    @GetMapping("/")
    public ResponseEntity<?> getAllUsers() {
        return RespHandler.genResp("All user returning", HttpStatus.OK, this.userService.getAllUsers(), Code.SUCCESS.getCode());
    }

    @GetMapping("/{userId}")
    public ResponseEntity getSingleUser(@PathVariable Long userId) {
        return RespHandler.genResp("Single User", HttpStatus.OK, this.userService.getUserById(userId), Code.SUCCESS.getCode());
    }
}
