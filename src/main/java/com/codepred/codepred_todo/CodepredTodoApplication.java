package com.codepred.codepred_todo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class CodepredTodoApplication {

    public static void main(String[] args) {
        SpringApplication.run(CodepredTodoApplication.class, args);
    }

}