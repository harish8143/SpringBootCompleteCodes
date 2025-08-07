package com.FetchingFromDb.ProductServiceData.Controller;

import com.FetchingFromDb.ProductServiceData.Entity.Product;
import com.FetchingFromDb.ProductServiceData.Repository.UserClient;
import com.FetchingFromDb.ProductServiceData.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductService service;

    @Autowired
    UserClient userClient;


//    @GetMapping("/greetMsg")
//    public String getmeta(){
//        return  service.getmeta();
//    }

    public String getData(){
        System.out.println("This is the message in the following criteria in the tearms of the situation in the following era");
        System.out.println("The Data has been meraged in the form of Json and JWT. And the merged data has been stored in the githib repositories");
        return "This is the Data is looking for";

    }

    @RequestMapping("/products")
    public String getQuestions(){
        return "These are the products";
    }

    @GetMapping("/allProducts")
    public List<Product> getAllProducts(){

        return service.getAllProducts();
    }

    @PostMapping("/addProduct")
    public Product addroduct(@RequestBody Product prod){
        return service.addProduct(prod);
    }

    @GetMapping(value = "/all", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Object> getAll() {
        return service.getData();
    }
}
