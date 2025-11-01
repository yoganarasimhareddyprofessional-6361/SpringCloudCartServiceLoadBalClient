package com.yog.eureka.loadbalclient.springcloudcartserviceloadbalclient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class SpringCloudCartServiceLoadBalClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringCloudCartServiceLoadBalClientApplication.class, args);
    }

}
