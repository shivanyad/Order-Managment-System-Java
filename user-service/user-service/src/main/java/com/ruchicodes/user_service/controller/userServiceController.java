package com.ruchicodes.user_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class userServiceController {

    @GetMapping("/api/users/health")
    public String healthCheck(){
        return "this service is up and running";

    }
}
