package com.midao.data.align;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.midao.data.align.domain.mapper")
public class MidaoDataAlignApplication {

    public static void main(String[] args) {
        SpringApplication.run(MidaoDataAlignApplication.class, args);
    }

}
