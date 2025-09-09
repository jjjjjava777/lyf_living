package com.lyf.lyfliving.commodity;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
@EnableDiscoveryClient
public class lyflivingcommodityApplication {
    public static void main(String[] args) {
        SpringApplication.run(lyflivingcommodityApplication.class, args);
    }
}
