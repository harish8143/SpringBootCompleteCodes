package com.FetchingFromDb.UserServiceData.Controller;


import com.FetchingFromDb.UserServiceData.Entity.Users;
import com.FetchingFromDb.UserServiceData.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    UserService service;

    @RequestMapping("/users")
    public String getUsers(){
        return "These are the Users which you are Looking for";
    }

    @GetMapping("/allUsers")
    public List<Users> getAllUsers(){
        return service.getAllUsers();
    }

    @PostMapping("/addUser")
    public Users addUser(@RequestBody Users user){
        System.out.println("This is the unifomr of the encyclic of the Backend on the initializing of the psql of the sql form Select * from Product");
        return service.addUser(user);
    }
}
