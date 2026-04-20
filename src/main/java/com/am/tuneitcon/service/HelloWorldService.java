package com.am.tuneitcon.service;

import com.am.tuneitcon.model.response.HelloWorldResponse;
import org.springframework.stereotype.Service;

@Service
public class HelloWorldService {

    public HelloWorldResponse getHelloMessage() {
        return HelloWorldResponse.builder()
                .message("Hello, World!")
                .build();
    }
}