package com.example.demo.feignclient;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.dto.QuestionDTO;
import com.example.demo.dto.Response;

/**
 * 
 * Here we mention the name of the service inside the @FeignClient
 * 
 **/
@FeignClient(name="QUESTION-SERVICE", fallbackFactory = QuestionClientFallbackFactory.class)
//@FeignClient(name="QUESTION-SERVICE")
public interface FeignClientInterface {
	
	@GetMapping("api/question/generate")
	public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam String category, @RequestParam Integer noOfQuestions);
	
	@PostMapping("api/question/getQuestions")
	public ResponseEntity<List<QuestionDTO>> getQuestionFromId(@RequestBody List<Integer> questionIds);
	
	@PostMapping("api/question/getScore")
	public ResponseEntity<Integer> getScore(@RequestBody List<Response> response);

}
