package com.pratifolio.quiz_service.controller;


import com.pratifolio.quiz_service.model.Quiz;
import com.pratifolio.quiz_service.model.QuizResponse;
import com.pratifolio.quiz_service.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @PostMapping("create")
    public ResponseEntity<?> createQuiz(@RequestParam("category") String category, @RequestParam("numQ") int numQ, @RequestParam("title") String title) {
        Quiz quiz = quizService.createQuiz(category, numQ, title);

        return new ResponseEntity<>(quiz, HttpStatus.CREATED);
    }

    @GetMapping("get/{id}")
    public ResponseEntity<?> getQuizQuestions(@PathVariable Integer id) {
        return quizService.getQuizQuestions(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<QuizResponse> response) {
        return quizService.calculateResult(id, response);
    }

}
