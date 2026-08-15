package com.midao.data.align;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@MapperScan("com.midao.data.align.domain.mapper")
@EnableFeignClients(basePackages = "com.midao")
public class MidaoDataAlignApplication {

    public static void main(String[] args) {
        SpringApplication.run(MidaoDataAlignApplication.class, args);
    }

}
