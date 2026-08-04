package com.midao.auth;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.midao.auth.domain.mapper")
public class MidaoAuthApplication {

    public static void main(String[] args) {
        SpringApplication.run(MidaoAuthApplication.class, args);
    }

}
