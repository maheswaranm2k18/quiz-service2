package com.example.demo.feignclient;

import java.util.Collections;
import java.util.List;

import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.example.demo.dto.QuestionDTO;
import com.example.demo.dto.Response;

@Component
public class QuestionClientFallbackFactory
        implements FallbackFactory<FeignClientInterface> {

    @Override
    public FeignClientInterface create(Throwable cause) {

        return new FeignClientInterface() {

            @Override
            public ResponseEntity<List<QuestionDTO>> getQuestionFromId(
                    List<Integer> questionIds) {

                System.out.println(
                        "Question Service unavailable. Error: "
                                + cause.getMessage());

                return ResponseEntity
                        .status(HttpStatus.SERVICE_UNAVAILABLE)
                        .body(Collections.emptyList());
            }

            @Override
            public ResponseEntity<List<Integer>> getQuestionsForQuiz(
                    String category,
                    Integer noOfQuestions) {

                System.out.println(
                        "Question Service unavailable. Error: "
                                + cause.getMessage());

                return ResponseEntity
                        .status(HttpStatus.SERVICE_UNAVAILABLE)
                        .body(Collections.emptyList());
            }

            @Override
            public ResponseEntity<Integer> getScore(
                    List<Response> response) {

                System.out.println(
                        "Question Service unavailable. Error: "
                                + cause.getMessage());

                return ResponseEntity
                        .status(HttpStatus.SERVICE_UNAVAILABLE)
                        .body(0);
            }
        };
    }
}