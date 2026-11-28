package com.archivalia.gateway;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
@SpringBootApplication
@EnableDiscoveryClient
public class ApiGatewayApplication { public static void main(String[] args){SpringApplication.run(ApiGatewayApplication.class,args);} }
