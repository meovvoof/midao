package com.midao.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.midao")
public class MidaoAuthApplication {

    public static void main(String[] args) {
        SpringApplication.run(MidaoAuthApplication.class, args);
    }

}
