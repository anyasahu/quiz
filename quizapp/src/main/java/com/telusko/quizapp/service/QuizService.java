package com.telusko.quizapp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.telusko.quizapp.dao.QuestionDao;
import com.telusko.quizapp.dao.QuizDao;
import com.telusko.quizapp.model.Question;
import com.telusko.quizapp.model.QuestionWrapper;
import com.telusko.quizapp.model.Quiz;
import com.telusko.quizapp.model.Response;

@Service
public class QuizService {
	@Autowired
	QuizDao quizdao;
	@Autowired
	QuestionDao questionDao;

	public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
		List<Question> questions=findRandomQuestionsByCategory(category,numQ);
		//creating a quiz
		Quiz quiz =new Quiz();
		quiz.setTitle(title);
		quiz.setQuestions(questions);
		quizdao.save(quiz);
		
		return new ResponseEntity<>("Success",HttpStatus.CREATED);
	
	}

	private List<Question> findRandomQuestionsByCategory(String category, int numQ) {
		// TODO Auto-generated method stub
		return null;
	}

	public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
		Optional<Quiz> quiz=quizdao.findById(id);
	
	List<Question> questionsFromDB=quiz.get().getQuestions();
	List<QuestionWrapper> QuestionsForUser=new ArrayList<>();
	for(Question q:questionsFromDB) {
			QuestionWrapper qw=new QuestionWrapper(q.getId(),q.getQuestionTitle(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4());
			QuestionsForUser.add(qw);
	}
	return new ResponseEntity<>(QuestionsForUser,HttpStatus.OK);
}
	public ResponseEntity<Integer> calculateResult(Integer id, List<Response> response){
		Quiz quiz=quizdao.findById(id).get();
		List<Question> questions=quiz.getQuestions();
		int right=0;
		int i=0;
		for(Response response1:response) {
			if(response1.getResponse().equals(questions.get(i).getRightAnswer()))
					right++;
					i++;
		}return new ResponseEntity<>(right,HttpStatus.OK);
	}
	
 
}
