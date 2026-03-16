package com.demo.aitool;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.demo.aitool.mapper")
public class AiToolCardApplication {
    public static void main(String[] args) {
        SpringApplication.run(AiToolCardApplication.class, args);
    }
}