# Java-Load-balancer
Overview

This project demonstrates a simple round-robin load balancer in Spring Boot, forwarding HTTP requests to multiple service instances running on different ports.

- Services: `k` Spring Boot instances (service-a) running on fixed ports.

- Load Balancer: A Spring Boot application that forwards requests in a round-robin manner.

- Goal: Distribute requests evenly across service instances.


```powershell
D:\JAVA-LOAD-BALANCER-
├───balancer
│   ├───.mvn
│   │   └───wrapper
│   ├───.vscode
│   ├───src
│   │   ├───main
│   │   │   ├───java
│   │   │   │   └───com
│   │   │   │       └───loadbalancer
│   │   │   │           ├───Controller
│   │   │   │           ├───registration
│   │   │   │           └───selector
│   │   │   └───resources
│   │   │       ├───static
│   │   │       └───templates
|
└───myservice
    ├───.mvn
    │   └───wrapper
    ├───.vscode
    ├───src
    │   ├───main
    │   │   ├───java
    │   │   │   └───com
    │   │   │       └───service
    │   │   │           └───controller
    │   │   └───resources
    │   │       ├───static
    │   │       └───templates

```



## Running the Project
``` powershell
cd myservice
mvn clean package

cd ../balancer
mvn clean package
```

## Start all services and the balancer
``` powershell
.\runner.ps1
```

## Test the load balancer
``` powershell
curl.exe http://localhost:8080/hello

```

## Output
Successive requests will cycle through the ports:

```powershell
Hello from instance running on port 8081
Hello from instance running on port 8082
Hello from instance running on port 8083

```