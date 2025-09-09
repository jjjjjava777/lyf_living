package com.lyf.lyfliving.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class LyflivingGatewayApplication {
    public static void main(String[] args) {
        SpringApplication.run(LyflivingGatewayApplication.class, args);
    }
}
