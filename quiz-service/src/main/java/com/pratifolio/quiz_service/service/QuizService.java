package com.pratifolio.quiz_service.service;

import com.pratifolio.quiz_service.dao.QuizDao;
import com.pratifolio.quiz_service.model.QuizResponse;
import com.pratifolio.quiz_service.feign.QuizInterface;
import com.pratifolio.quiz_service.model.QuestionWrapper;
import com.pratifolio.quiz_service.model.Quiz;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    private QuizDao quizDao;

    @Autowired
    private QuizInterface quizInterface;

    public Quiz createQuiz(String category, int numQ, String title) {

        List<Integer> questionIds = quizInterface.generateQuestionForQuiz(category, numQ).getBody();

        Quiz quiz = new Quiz();

        quiz.setTitle(title);
        quiz.setQuestionIds(questionIds);

        return quizDao.save(quiz);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
        List<Integer> questionIds = quizDao.findById(id).get().getQuestionIds();

        List<QuestionWrapper> userQuestions = quizInterface.getQuestionsFromId(questionIds).getBody();

        return new ResponseEntity<>(userQuestions, HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<QuizResponse> responses) {
        Integer ans = quizInterface.getScore(responses).getBody();

        return new ResponseEntity<>(ans, HttpStatus.OK);
    }
}
