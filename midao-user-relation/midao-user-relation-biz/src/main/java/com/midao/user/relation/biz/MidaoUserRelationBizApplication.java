package com.midao.user.relation.biz;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@MapperScan("com.midao.user.relation.biz.domain.mapper")
@EnableFeignClients(basePackages = "com.midao")
public class MidaoUserRelationBizApplication {

    public static void main(String[] args) {
        SpringApplication.run(MidaoUserRelationBizApplication.class, args);
    }

}
