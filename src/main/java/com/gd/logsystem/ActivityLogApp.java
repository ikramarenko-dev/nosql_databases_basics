package com.gd.logsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class ActivityLogApp {

    public static void main(String[] args) {
        SpringApplication.run(ActivityLogApp.class, args);
    }
}