package com.example.SimpleWebApp.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//@Controller
//@ResponseBody
@RestController
public class HomeController {
    @RequestMapping("/")
    public String greet()
    {
        return "Welcome";
    }
    @RequestMapping("/about")
    public String about()
    {
        return "I am Manisha";
    }
}
