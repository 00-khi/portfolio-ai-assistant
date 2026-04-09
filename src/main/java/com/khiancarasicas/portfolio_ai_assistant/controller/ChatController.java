package com.khiancarasicas.portfolio_ai_assistant.controller;

import com.khiancarasicas.portfolio_ai_assistant.dto.ChatRequest;
import com.khiancarasicas.portfolio_ai_assistant.dto.ChatResponse;
import com.khiancarasicas.portfolio_ai_assistant.service.ChatService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

  private final ChatService chatService;

  public ChatController(ChatService chatService) {
    this.chatService = chatService;
  }

  @PostMapping
  public ChatResponse chat(@RequestBody ChatRequest request) {
    String answer = chatService.ask(request.message());
    return new ChatResponse(answer);
  }
}