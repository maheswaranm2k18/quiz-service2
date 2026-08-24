package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dto.QuestionDTO;
import com.example.demo.dto.Response;
import com.example.demo.entity.Quiz;
import com.example.demo.feignclient.FeignClientInterface;
import com.example.demo.repo.QuizRepo;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class QuizService {
	
	@Autowired
	QuizRepo quizRepo;
	
	@Autowired
	FeignClientInterface feignClient;
	
//	public ResponseEntity<String> createQuiz(String category, int noOfQuestion, String title) {
//		List<Integer> question = (List<Integer>) feignClient.getQuestionsForQuiz(category, noOfQuestion).getBody();
//		Quiz quiz = new Quiz();
//		quiz.setTitle(title);
//		quiz.setQuestion(question);
//		quizRepo.save(quiz);
//		return new ResponseEntity<>("Quiz created successfully", HttpStatus.OK);
//	}
	
	public ResponseEntity<String> createQuiz(
	        String category,
	        int noOfQuestion,
	        String title) {

	    ResponseEntity<List<Integer>> response =
	            feignClient.getQuestionsForQuiz(
	                    category,
	                    noOfQuestion);

	    List<Integer> questions = response.getBody();

	    if (questions == null || questions.isEmpty()) {
	        return ResponseEntity
	                .status(HttpStatus.SERVICE_UNAVAILABLE)
	                .body("Question Service is unavailable");
	    }

	    Quiz quiz = new Quiz();
	    quiz.setTitle(title);
	    quiz.setQuestion(questions);

	    quizRepo.save(quiz);

	    return ResponseEntity.ok("Quiz created successfully");
	}
	
	public ResponseEntity<List<QuestionDTO>> getQuizQuestions(Integer id) {
		// TODO Auto-generated method stub
		Quiz quiz = quizRepo.findById(id).get();
		List<Integer> ids = quiz.getQuestion();

		ResponseEntity<List<QuestionDTO>> questionList = (ResponseEntity<List<QuestionDTO>>) feignClient.getQuestionFromId(ids);

		return questionList;
	}

	public ResponseEntity<Integer> calculateResult(Integer id, List<Response> response) {
		// TODO Auto-generated method stub
		ResponseEntity<Integer> score = (ResponseEntity<Integer>) feignClient.getScore(response);
		return score;
	}

}

//package com.example.demo.service;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//
//import com.example.demo.dto.QuestionDTO;
//import com.example.demo.dto.Response;
//import com.example.demo.entity.Quiz;
//import com.example.demo.feignclient.FeignClientInterface;
//import com.example.demo.repo.QuizRepo;
//
//import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
//
//@Service
//public class QuizService {
//
//    @Autowired
//    private QuizRepo quizRepo;
//
//    @Autowired
//    private FeignClientInterface feignClient;
//
//    @CircuitBreaker(
//            name = "QUESTION-SERVICE",
//            fallbackMethod = "createQuizFallback"
//    )
//    public ResponseEntity<String> createQuiz(
//            String category,
//            int noOfQuestion,
//            String title) {
//
//        ResponseEntity<List<Integer>> response =
//                feignClient.getQuestionsForQuiz(
//                        category,
//                        noOfQuestion);
//
//        List<Integer> question = response.getBody();
//
//        if (question == null || question.isEmpty()) {
//
//            return ResponseEntity
//                    .status(HttpStatus.SERVICE_UNAVAILABLE)
//                    .body("Unable to get questions from Question Service");
//        }
//
//        Quiz quiz = new Quiz();
//
//        quiz.setTitle(title);
//        quiz.setQuestion(question);
//
//        quizRepo.save(quiz);
//
//        return ResponseEntity.ok(
//                "Quiz created successfully");
//    }
//
//    public ResponseEntity<String> createQuizFallback(
//            String category,
//            int noOfQuestion,
//            String title,
//            Throwable ex) {
//
//        System.out.println(
//                "Question Service unavailable: "
//                        + ex.getMessage());
//
//        return ResponseEntity
//                .status(HttpStatus.SERVICE_UNAVAILABLE)
//                .body("Question Service is currently unavailable");
//    }
//
//    @CircuitBreaker(
//            name = "QUESTION-SERVICE",
//            fallbackMethod = "getQuizQuestionsFallback"
//    )
//    public ResponseEntity<List<QuestionDTO>> getQuizQuestions(
//            Integer id) {
//
//        Quiz quiz = quizRepo.findById(id)
//                .orElseThrow(
//                        () -> new RuntimeException(
//                                "Quiz not found: " + id));
//
//        List<Integer> ids = quiz.getQuestion();
//
//        return feignClient.getQuestionFromId(ids);
//    }
//
//    public ResponseEntity<List<QuestionDTO>> getQuizQuestionsFallback(
//            Integer id,
//            Throwable ex) {
//
//        System.out.println(
//                "Question Service unavailable: "
//                        + ex.getMessage());
//
//        return ResponseEntity
//                .status(HttpStatus.SERVICE_UNAVAILABLE)
//                .body(List.of());
//    }
//
//    @CircuitBreaker(
//            name = "QUESTION-SERVICE",
//            fallbackMethod = "calculateResultFallback"
//    )
//    public ResponseEntity<Integer> calculateResult(
//            Integer id,
//            List<Response> response) {
//
//        return feignClient.getScore(response);
//    }
//
//    public ResponseEntity<Integer> calculateResultFallback(
//            Integer id,
//            List<Response> response,
//            Throwable ex) {
//
//        System.out.println(
//                "Question Service unavailable: "
//                        + ex.getMessage());
//
//        return ResponseEntity
//                .status(HttpStatus.SERVICE_UNAVAILABLE)
//                .body(0);
//    }
//}
