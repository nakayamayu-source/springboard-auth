package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories("com.example.demo.repository")  // 追加
public class SpringBootAuthApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringBootAuthApplication.class, args);
    }
}
