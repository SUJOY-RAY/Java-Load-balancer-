package com.loadbalancer.registration;

import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class ServiceRegistry {
    private final List<String> instances = List.of(
        "http://localhost:8081",
        "http://localhost:8082",
        "http://localhost:8083"
    );

    public List<String> getInstances() {
        return instances;
    }
}
