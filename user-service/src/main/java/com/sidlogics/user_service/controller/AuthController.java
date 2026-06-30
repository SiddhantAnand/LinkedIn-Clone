package com.sidlogics.user_service.controller;

import com.sidlogics.user_service.dto.LoginDto;
import com.sidlogics.user_service.dto.SignUpDto;
import com.sidlogics.user_service.dto.UserDto;
import com.sidlogics.user_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<UserDto> signup(@RequestBody SignUpDto signUpDto){
        UserDto userDto = userService.signup(signUpDto);
        return new ResponseEntity<>(userDto, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDto loginDto){
        String token = userService.login(loginDto);
        return new ResponseEntity<>(token, HttpStatus.OK);
    }
}
