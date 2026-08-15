package com.midao.search.biz;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@MapperScan("com.midao.search.biz.domain.mapper")
@EnableScheduling
public class MidaoSearchApplication {

    public static void main(String[] args) {
        SpringApplication.run(MidaoSearchApplication.class, args);
    }

}

