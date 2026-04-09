package com.khiancarasicas.portfolio_ai_assistant.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.khiancarasicas.portfolio_ai_assistant.dto.ChatResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(Exception.class)
  public ChatResponse handleException(Exception e) {
    Throwable rootError = e;
    while (rootError.getCause() != null) {
      rootError = rootError.getCause();
    }

    String errorMessage = rootError.getMessage();
    System.out.println("[ROOT ERROR] : " + errorMessage);

    String response = "Sorry, I'm not able to answer that right now.";

    return new ChatResponse(response);
  }
}