package com.FetchingFromDb.FetchingFromDB.Controller;

import com.FetchingFromDb.FetchingFromDB.Entity.Product;
import com.FetchingFromDb.FetchingFromDB.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000/")//React Native or React web Configuration server
@RestController
public class ProductController {

    @Autowired
    ProductService service;

    @RequestMapping("/all")
    public String getProducts(){
        return "These are the list of Products which you are looking for";
    }

    @GetMapping("/prod")
    public List<Product> getAllProducts(){
     return    service.getAllProducts();
    }

    @PostMapping("/addProduct")
    public Product addProduct(  @RequestBody Product product){
        return service.addProduct(product);

    }
}
