package com.loadbalancer.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.loadbalancer.registration.ServiceRegistry;
import com.loadbalancer.selector.RoundRobinLoadBalancer;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class LoadBalancerController {
    private final ServiceRegistry registry;
    private final RoundRobinLoadBalancer lb;
    public final RestTemplate restTemplate = new RestTemplate();

    public LoadBalancerController(ServiceRegistry registry, RoundRobinLoadBalancer lb) {
        this.registry = registry;
        this.lb = lb;
    }

    @GetMapping("/hello")
    public ResponseEntity<String> forward() {
        String target = lb.choose(registry.getInstances());
        return restTemplate.getForEntity(target + "/hello", String.class);
    }

}
