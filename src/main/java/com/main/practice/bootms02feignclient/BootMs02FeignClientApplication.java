package com.main.practice.bootms02feignclient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class BootMs02FeignClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(BootMs02FeignClientApplication.class, args);
    }

}
