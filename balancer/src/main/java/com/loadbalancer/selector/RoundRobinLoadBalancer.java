package com.loadbalancer.selector;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Component;

@Component
public class RoundRobinLoadBalancer {
    private final AtomicInteger index = new AtomicInteger(0);

    public String choose(List<String> instances) {
        int pos = Math.abs(index.getAndIncrement() % instances.size());
        return instances.get(pos);
    }
}
