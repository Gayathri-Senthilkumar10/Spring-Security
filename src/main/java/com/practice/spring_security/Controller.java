package com.practice.spring_security;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    @GetMapping("/private/hello")
    public String privateHello(){
        return "Hello World";
    }
    @GetMapping("/public/hellow")
    public String publicHello(){
        return "Hello Guys, Hope you all good";
    }

    @PostMapping("/test")
    public String test() {
        return "test post method";
    }
}
