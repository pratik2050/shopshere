package com.pratifolio.question_service.service;

import com.pratifolio.question_service.dao.QuestionDao;
import com.pratifolio.question_service.model.Question;
import com.pratifolio.question_service.model.QuestionWrapper;
import com.pratifolio.question_service.model.QuizResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    private QuestionDao questionDao;

    public List<Question> getAllQuestion() {
        return questionDao.findAll();
    }

    public List<Question> getQuestionsByCategory(String category) {
        return questionDao.findByCategory(category);
    }

    public String addQuestion(Question question) {
        try {
            questionDao.save(question);
            return "Success";
        } catch (Exception exception) {
            System.out.println(exception.getMessage());
            return null;
        }
    }

    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String category, Integer numQ) {
        List<Integer> questions = questionDao.findRandomQuestionsByCategory(category, numQ);

        return new ResponseEntity<>(questions, HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(List<Integer> questionIds) {
        List<QuestionWrapper> questionWrappers = new ArrayList<>();
        List<Question> questions = new ArrayList<>();

        for (Integer q : questionIds) {
            questions.add(questionDao.findById(q).get());
        }

        for (Question q : questions) {
            QuestionWrapper wrapper = new QuestionWrapper(
                    q.getId(),
                    q.getQuestionTitle(),
                    q.getOption1(),
                    q.getOption2(),
                    q.getOption3(),
                    q.getOption4()
            );

            questionWrappers.add(wrapper);
        }


        return new ResponseEntity<>(questionWrappers, HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<QuizResponse> responses) {
        int ans = 0;

        for (int i = 0; i < responses.size(); i++) {
            Question question = questionDao.findById(responses.get(i).getId()).get();

            if (responses.get(i).getResponse().equals(question.getRightAnswer()))
                ans++;
        }

        return new ResponseEntity<>(ans, HttpStatus.OK);
    }
}
