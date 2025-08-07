package com.FetchingFromDb.ProductServiceData.Repository;

import org.apache.catalina.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

//@FeignClient(name = "user-service", url = "http://localhost:8081")
@FeignClient(name = "user-service", url = "http://localhost:8081")
public interface UserClient {

    @GetMapping("/users")
    List<User> getAllUsers();
}
