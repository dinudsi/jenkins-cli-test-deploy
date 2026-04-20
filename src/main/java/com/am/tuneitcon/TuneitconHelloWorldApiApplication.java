package com.am.tuneitcon;

import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan({"com.am.tuneitcon"})
public class TuneitconHelloWorldApiApplication {

    public static void main(String[] args) {
        new SpringApplicationBuilder(TuneitconHelloWorldApiApplication.class)
                .properties("spring.config.location=${CONFIG_PATH:file:./config/application.properties}")
                .run(args);
    }
}