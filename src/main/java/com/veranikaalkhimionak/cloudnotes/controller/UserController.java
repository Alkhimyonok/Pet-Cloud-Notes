package com.veranikaalkhimionak.cloudnotes.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    @GetMapping("/hello-world")
    public String hello() {
        System.out.println("Hello world");
        return "Hello world";
    }
}
