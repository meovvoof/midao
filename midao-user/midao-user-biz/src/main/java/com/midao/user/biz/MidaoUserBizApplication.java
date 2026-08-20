package com.midao.user.biz;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@MapperScan("com.midao.user.biz.domain.mapper")
@EnableFeignClients(basePackages = "com.midao")
@ComponentScan({"com.midao.user.biz", "com.midao.count"}) // 多模块扫描
public class MidaoUserBizApplication {

    public static void main(String[] args) {
        SpringApplication.run(MidaoUserBizApplication.class, args);
    }

}
