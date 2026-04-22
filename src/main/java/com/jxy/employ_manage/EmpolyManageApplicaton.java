package com.jxy.employ_manage;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.jxy.employ_manage")
public class EmpolyManageApplicaton {

    public static void main(String[] args) {
        SpringApplication.run(EmpolyManageApplicaton.class, args);
    }

}
