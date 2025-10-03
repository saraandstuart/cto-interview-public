package com.citi.cto.ctointerviewpublic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class CtoInterviewPublicApplication {

    public static void main(String[] args) {
        SpringApplication.run(CtoInterviewPublicApplication.class, args);
    }

}
