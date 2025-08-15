package com.example.rest.webservices.restful_web_services;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {

    @GetMapping("/hello")
    public String helloworld(){
        return "Hello world";
    }

    @GetMapping("/hello-world-bean")
    public HelloWorldBean helloworldbean()
    {
        return new HelloWorldBean("Hello world");
    }

    @GetMapping("/hello-world/{name}")
    public HelloWorldBean helloworldbean(@PathVariable String name)
    {
        return new HelloWorldBean("Hello world"+name);
    }

}
