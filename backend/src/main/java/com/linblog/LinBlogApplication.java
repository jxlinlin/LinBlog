package com.linblog;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.linblog.mapper")
public class LinBlogApplication {

    public static void main(String[] args) {
        SpringApplication.run(LinBlogApplication.class, args);
    }
}