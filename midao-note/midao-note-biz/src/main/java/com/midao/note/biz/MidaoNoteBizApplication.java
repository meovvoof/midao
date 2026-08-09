package com.midao.note.biz;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@MapperScan("com.midao.note.biz.domain.mapper")
@EnableFeignClients(basePackages = "com.midao")
public class MidaoNoteBizApplication {

    public static void main(String[] args) {
        SpringApplication.run(MidaoNoteBizApplication.class, args);
    }

}
