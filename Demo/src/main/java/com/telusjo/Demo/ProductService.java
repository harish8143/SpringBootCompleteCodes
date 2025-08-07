package com.telusjo.Demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    Productrepo repo;


//    List<Product>products=new ArrayList<>( Arrays.asList (
//            new Product(101,"Laptop",48899),
//            new Product(102,"Iphone",78678),
//            new Product(103,"Samsung Mobile",9878)
//    ));

    public List<Product> getAllProducts(){
        return repo.findAll();
    }

    public Product getProductById(int prodId) {
//        return products.stream().filter(p->p.getProdId()==prodId)
//                .findFirst().get();
        return repo.findById(prodId).orElse(new Product());
    }

    public void addProduct(Product prod) {
//        products.add(prod);
        System.out.println("This is the repository Layer in the form of the Intergration Layer");
        repo.save(prod);
    }

    public void updateProduct(Product prod) {
        repo.save(prod);
    }

    public void deleteProduct(Product prod) {
        repo.delete(prod);
    }
}
