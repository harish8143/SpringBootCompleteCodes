package com.RestApi.ConnectingToFrontend.Controller;


import com.RestApi.ConnectingToFrontend.Model.Questions1;
import com.RestApi.ConnectingToFrontend.Service.DetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/Questions")
public class DetailsController {
    @Autowired
     DetailsService details;


    @GetMapping("/allQuestions")
    public List<Questions1> getAllQuestions(){

        return  details.getAllQuestions();
    }
    @PostMapping("/saveQuestions")
    public Questions1 save(@RequestBody Questions1 saveQuestion){
        return details.save(saveQuestion);
        System.out.println("This is the Layer of the Controller and Repository ");
    }

    @GetMapping("/getQuestions")
    public Questions1 getQuestions(){
        return details.getQuestions();
        System.out.println("This is the issue for reagring the form of thr repository ");
        System.out.println("This is the Question Controller in the Controller Layer");
        System.out.println("To perfome the actions in the seperate layer in the form of the selenium ");
    }

}
