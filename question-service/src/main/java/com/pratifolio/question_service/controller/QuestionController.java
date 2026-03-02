package com.pratifolio.question_service.controller;

import com.pratifolio.question_service.model.Question;
import com.pratifolio.question_service.model.QuestionWrapper;
import com.pratifolio.question_service.model.QuizResponse;
import com.pratifolio.question_service.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @GetMapping("allQuestions")
    public ResponseEntity<List<Question>> getAllQuestions() {
        List<Question> questionList = questionService.getAllQuestion();

        if (questionList.isEmpty())
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        System.out.println(questionList);

        return new ResponseEntity<>(questionList, HttpStatus.OK);
    }

    @GetMapping("category/{category}")
    public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category) {
        List<Question> questions = questionService.getQuestionsByCategory(category);

        return new ResponseEntity<>(questions, HttpStatus.OK);
    }

    @PostMapping("addQuestion")
    public ResponseEntity<?> addQuestion(@RequestBody Question question) {
        String res = questionService.addQuestion(question);

        if (res != null)
            return new ResponseEntity<>("Created", HttpStatus.CREATED);

        return new ResponseEntity<>("Error Creating User", HttpStatus.BAD_REQUEST);
    }

    @GetMapping("generate")
    public ResponseEntity<List<Integer>> generateQuestionForQuiz(@RequestParam String category, @RequestParam Integer numQ) {
        return questionService.getQuestionsForQuiz(category, numQ);
    }

    @PostMapping("getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer> questionIds) {
        return questionService.getQuestionsFromId(questionIds);
    }

    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<QuizResponse> responses) {
        return questionService.getScore(responses);
    }

}
