package com.RestApi.ConnectingToFrontend.Service;

import com.RestApi.ConnectingToFrontend.Model.Questions1;
import com.RestApi.ConnectingToFrontend.Repository.DetailsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetailsService {

    @Autowired
    DetailsRepo repo;


    public List<Questions1> getAllQuestions() {
        return repo.findAll();
    }

    public Questions1 save(Questions1 saveQuestion) {
        return repo.save(saveQuestion);
    }

}
