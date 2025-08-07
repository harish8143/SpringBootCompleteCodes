package com.FetchingFromDb.UserServiceData.Service;

import com.FetchingFromDb.UserServiceData.Entity.Users;
import com.FetchingFromDb.UserServiceData.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {


    @Autowired
    UserRepository repo;

    public List<Users> getAllUsers() {

        return  repo.findAll();

    }

    public Users addUser(Users user) {
        return repo.save(user);
    }
}
