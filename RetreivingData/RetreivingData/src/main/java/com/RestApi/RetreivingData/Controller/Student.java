package com.RestApi.RetreivingData.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class Student {

    @GetMapping("/")
    public String getStudent(){
        return "Hello This is the Web page You are Lokking for";
    }
}
