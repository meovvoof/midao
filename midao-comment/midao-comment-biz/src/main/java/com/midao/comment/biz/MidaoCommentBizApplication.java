package com.midao.comment.biz;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.retry.annotation.EnableRetry;

@SpringBootApplication
@MapperScan("com.midao.comment.biz.domain.mapper")
@EnableRetry
@EnableFeignClients(basePackages = "com.midao")
public class MidaoCommentBizApplication {

    public static void main(String[] args) {
        SpringApplication.run(MidaoCommentBizApplication.class, args);
    }

}

