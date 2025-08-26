package com.example.quiz_service.Controller;



import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.quiz_service.modal.QuestionWrapper;
import com.example.quiz_service.modal.QuizDto;
import com.example.quiz_service.modal.Response; 
import com.example.quiz_service.service.QuizService;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/quiz")
public class QuizController 
{
    @Autowired
    QuizService quizService;

    @PostMapping("create")
    public  ResponseEntity<String> createQuiz(@RequestBody QuizDto quizDto) {

        
return quizService.createQuiz(quizDto.getCategoryName(),quizDto.getNumQuestions(),quizDto.getTitle());


    }
  
  

      @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestion(@PathVariable int id)
{
return quizService.getQuizQuestion(id);
        // Assuming you have a method in QuizService to get questions by quiz ID

       

    }
    
    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id,@RequestBody List<Response> responses) {
        //TODO: process POST request
        
        return quizService.calculateResult(id, responses);
    }
    

}
