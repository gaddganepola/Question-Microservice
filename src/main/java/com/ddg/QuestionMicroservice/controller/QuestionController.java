package com.ddg.QuestionMicroservice.controller;


import com.ddg.QuestionMicroservice.model.Question;
import com.ddg.QuestionMicroservice.model.QuestionWrapper;
import com.ddg.QuestionMicroservice.model.Response;
import com.ddg.QuestionMicroservice.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @GetMapping("/all-questions")
    public ResponseEntity<List<Question>> getAllQuestions() {
        return questionService.getAllQuestions();
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category) {
        return questionService.getQuestionsByCategory(category);
    }

    @PostMapping("/add-question")
    public ResponseEntity<Question> addQuestion(@RequestBody Question question) {
        return questionService.addQuestion(question);
    }

    @GetMapping("/generate")
    public ResponseEntity<List<Integer>> getRandomQuestionsByCategory(@RequestParam String category, @RequestParam int noOfQuestions) {
        return questionService.getRandomQuestionsByCategory(category, noOfQuestions);
    }

    @PostMapping("/get-questions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromIds(@RequestBody List<Integer> questionIds) {
        return questionService.getQuestionsFromIds(questionIds);
    }

    @PostMapping("/get-score")
    public ResponseEntity<Integer> calculateScore(@RequestBody List<Response> responses) {
        return questionService.calculateScore(responses);
    }

}
