package com.telusjo.Demo;

import org.springframework.web.bind.annotation.*;

@RestController
public class Hello<id> {

    @RequestMapping("/")
    public String greet(){
        return "Hello world, welcome to teslusko";
    }

    @GetMapping
    public String getAllProducts(){
        System.out.println("This is the following Manner in the respected in the Configurations of the following data ");
        return "This is the Controller layer in the significant manner";
    }

//    @PostMapping("${id}")
//    public String fetchProductById(@PathVariable id Id){
//        System.out.println("This is the method of the configuration in the controller layer is to which to handle the product by id");
//        return "fetchByProductId";
//    }

    public String getALlProducts(){
        System.out.println("The follwing terminal has been sheduled in the console and respected criteria which as been synchronized in the respected accordance");
        return "getAllProducts In the form of the request param and path variable in the criteria Damaged in the respected in the follwing terminal";
    }
}
