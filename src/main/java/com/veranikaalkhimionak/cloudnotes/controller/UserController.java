package com.veranikaalkhimionak.cloudnotes.controller;

import com.veranikaalkhimionak.cloudnotes.dto.UserDto;
import com.veranikaalkhimionak.cloudnotes.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @GetMapping("/hello-world")
    public ResponseEntity<String> hello() {
        System.out.println("Hello world");
        return new ResponseEntity<>("Hello world", HttpStatus.OK);
    }

    //todo: @Valid
    //todo: ResponseEntity
    //todo: global esception handler
    @PostMapping("/signup")
    public ResponseEntity<UserDto> signup(@RequestBody UserDto userDto) {
        System.out.println("signup started");
        UserDto createdUser = userService.registerUser(userDto);
        return new ResponseEntity<>(createdUser, HttpStatus.OK);
    }

}
