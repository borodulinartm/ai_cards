package com.demo.aitool;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * AI Tool Card Demo Application entry point
 *
 * @author Borodulin Artem
 * @since 2026-03-16
 */
@SpringBootApplication
@MapperScan("com.demo.aitool.mapper")
public class AiToolCardApplication {

    /**
     * Main method to start the Spring Boot application
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(AiToolCardApplication.class, args);
    }
}