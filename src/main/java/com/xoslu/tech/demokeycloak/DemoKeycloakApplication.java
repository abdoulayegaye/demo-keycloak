package com.xoslu.tech.demokeycloak;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class DemoKeycloakApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoKeycloakApplication.class, args);
    }

}
