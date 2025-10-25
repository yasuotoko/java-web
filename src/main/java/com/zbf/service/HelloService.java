package com.zbf.service;

import org.springframework.stereotype.Service;

@Service
public class HelloService {

    public String sayHello(){
        System.out.println("hello");
        return "hello servlet ,im  helloService ,create by spring ";
    }
}
