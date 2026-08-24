package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.QuestionDTO;
import com.example.demo.dto.QuizDTO;
import com.example.demo.dto.Response;
import com.example.demo.feignclient.FeignClientInterface;
import com.example.demo.service.QuizService;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {
	
	@Autowired
	QuizService quizService;
	
	@Autowired
	FeignClientInterface feignClient;
	
	@PostMapping("/create")
	public ResponseEntity<String> createQuiz(@RequestBody QuizDTO quizDto) {
		return quizService.createQuiz(quizDto.getCategoryName(), quizDto.getNoOfQuestion(), quizDto.getTitle());
	}
	
	@GetMapping("getQuiz/{id}")
	public ResponseEntity<List<QuestionDTO>> getQuizQuestion(@PathVariable Integer id) {
		return quizService.getQuizQuestions(id);
	}
	
	@PostMapping("submit/{id}")
	public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<Response> response) {
		return quizService.calculateResult(id, response);
	}

}
