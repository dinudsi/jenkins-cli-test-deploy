package com.am.tuneitcon.controller;

import com.am.tuneitcon.model.response.HelloWorldResponse;
import com.am.tuneitcon.service.HelloWorldService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/helloWorld")
@RequiredArgsConstructor
public class HelloWorldController {

    private final HelloWorldService helloWorldService;

    @GetMapping
    public ResponseEntity<HelloWorldResponse> getHello() {
        log.info("Fetching hello world message");
        HelloWorldResponse response = helloWorldService.getHelloMessage();
        log.debug("Hello world message retrieved: {}", response.getMessage());
        return ResponseEntity.ok(response);
    }
}