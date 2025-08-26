package com.example.quiz_service.Dao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.quiz_service.modal.Quiz;

@Repository
public interface QuizDao  extends JpaRepository<Quiz,Integer>
 {

}
