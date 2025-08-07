package com.FetchingFromDb.ProductServiceData.Service;

import com.FetchingFromDb.ProductServiceData.Entity.Product;
import com.FetchingFromDb.ProductServiceData.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepository repo;

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product addProduct(Product prod) {
        return repo.save(prod);
    }


    public List<Object> getData() {
        System.out.println("This is the required informatin in the form ");
        return Collections.singletonList(repo.findAll());
    }
}
