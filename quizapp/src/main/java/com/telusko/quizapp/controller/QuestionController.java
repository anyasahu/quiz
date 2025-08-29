package com.telusko.quizapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.telusko.quizapp.model.Question;
import com.telusko.quizapp.service.QuestionService;

@RestController//used to create restful service
@RequestMapping("/question")
public class QuestionController {
	@Autowired
	QuestionService qs;
	
	@GetMapping	("/allQuestions")
	public ResponseEntity<List<Question>> getAllQuestions() {
		return qs.getAllQuestions();
	}
	@GetMapping("/category/{category}")//String category tells you the path of the category or whatever is inside the braces of get mapping
	public ResponseEntity<List<Question>> getQuestionByCategory(@PathVariable String category ){
	return qs.getQuestionByCategory(category);	
	}
	@PostMapping("/add")
	public  ResponseEntity<String> addQuestion(@RequestBody Question question) {
		return qs.addQuestion(question);
		 
	}	
	
	
}
