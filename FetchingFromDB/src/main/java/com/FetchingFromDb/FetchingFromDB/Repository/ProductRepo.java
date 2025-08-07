package com.FetchingFromDb.FetchingFromDB.Repository;

import com.FetchingFromDb.FetchingFromDB.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {
}
