package com.FetchingFromDb.FetchingFromDB.Service;

import com.FetchingFromDb.FetchingFromDB.Entity.Product;
import com.FetchingFromDb.FetchingFromDB.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepo repo;

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product addProduct(Product product) {
        return repo.save(product);
    }


}
