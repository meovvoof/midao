package com.midao.user.biz;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@MapperScan("com.midao.user.biz.domain.mapper")
@EnableFeignClients(basePackages = "com.midao")
public class MidaoUserBizApplication {

    public static void main(String[] args) {
        SpringApplication.run(MidaoUserBizApplication.class, args);
    }

}
