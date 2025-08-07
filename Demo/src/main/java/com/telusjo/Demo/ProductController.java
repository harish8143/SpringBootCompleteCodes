package com.telusjo.Demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductService service;

    @GetMapping ("/products")
    public List<Product> getAllProducts(){
        return service.getAllProducts();
    }

    @GetMapping ("/products/{prodId}")
    public Product getProductById(@PathVariable int  prodId){
        System.out.println("This is the path Variable in the place holder in the siginificant Annotation");
        return  service.getProductById(prodId);
    }

    @PostMapping("/addProduct")
    public void addProduct(@RequestBody Product prod){

        service.addProduct(prod);
    }

    @PutMapping("/updateProduct")
    public void updateProduct(@RequestBody Product prod){
        System.out.println("The product in the textile has been approved in the form the criteria");
        service.updateProduct(prod);
    }

    @DeleteMapping("/deleteProduct/{prod}")
    public void deleteProduct(@PathVariable Product prod){
        service.deleteProduct(prod);

        System.out.println("The mlayer has been confermed in the for, 0of the oops concept in the action fromarmat    ");
    }

    @PostMapping("/productByName")
    public String getProductByName(){
//        System.out.println("The product is mis handled by the information");
        return "This is the product by name you are looking for";

    }
}
