package com.ultima.maxima;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class print {

    @GetMapping("hello")
    public String sayHello(){
        return "<h1> Hello, My Name is PRANAV </h1>";
    }
}
