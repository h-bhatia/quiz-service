package com.example.quiz_service.service;



import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


import com.example.quiz_service.Dao.QuizDao;
import com.example.quiz_service.Feign.QuizInterface;
import com.example.quiz_service.modal.QuestionWrapper;
import com.example.quiz_service.modal.Quiz;
import com.example.quiz_service.modal.Response;

@Service
public class QuizService 
{
    @Autowired
    QuizDao quizDao;
@Autowired   
QuizInterface quizInterface;
 

    public   ResponseEntity<String> createQuiz(String category, Integer numQ, String title) {
        List<Integer> questions = quizInterface.getQuestionsForQuiz(category, numQ).getBody();        
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questions);
        quizDao.save(quiz); 
        return new ResponseEntity<>("Success",HttpStatus.CREATED);
    }
 
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestion(int id) {

        Quiz quiz=quizDao.findById(id).get();
        List<Integer> questionIds = quiz.getQuestionIds();
       ResponseEntity<List<QuestionWrapper>> questions= quizInterface.getQuestionFromId(questionIds);
                 

       return questions;
        

      
    }

   public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) 
   {

ResponseEntity<Integer> score = quizInterface.getScore(responses);
return score;


 
}
}