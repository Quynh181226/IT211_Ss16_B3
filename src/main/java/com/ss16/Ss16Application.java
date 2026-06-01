package com.ss16;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class Ss16Application {

    public static void main(String[] args) {
        SpringApplication.run(Ss16Application.class, args);
    }

}
