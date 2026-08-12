package com.midao.count.biz;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.midao.count.biz.domain.mapper")
public class MidaoCountBizApplication {

    public static void main(String[] args) {
        SpringApplication.run(MidaoCountBizApplication.class, args);
    }

}
