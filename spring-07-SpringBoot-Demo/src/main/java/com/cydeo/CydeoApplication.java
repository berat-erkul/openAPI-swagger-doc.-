package com.cydeo;

import com.cydeo.config.AppConfigData;
import com.cydeo.config.DBConfigData;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CydeoApplication {

    public static void main(String[] args) {
     ApplicationContext container = SpringApplication.run(CydeoApplication.class, args);

        String str = container.getBean(String.class);
        System.out.println(str);
        AppConfigData appConfigData = container.getBean(AppConfigData.class);
        System.out.println("appConfigData.getUsername() = " + appConfigData.getUsername());
        System.out.println("appConfigData.getPassword() = " + appConfigData.getPassword());
        System.out.println("appConfigData.getUrl() = " + appConfigData.getUrl());

        DBConfigData data = container.getBean(DBConfigData.class);
        System.out.println("data.getUsername() = " + data.getUsername());
        System.out.println("data.getPassword() = " + data.getPassword());
        System.out.println("data.getType() = " + data.getType());
    }

    @Bean
    public String str1(){
        return "Cydeo";
    }

}
