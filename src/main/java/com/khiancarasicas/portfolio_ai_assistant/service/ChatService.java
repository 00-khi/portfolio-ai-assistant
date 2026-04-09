package com.khiancarasicas.portfolio_ai_assistant.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

  private final ChatClient chatClient;
  private final DocumentService documentService;

  public ChatService(ChatClient.Builder builder, DocumentService documentService) {
    this.chatClient = builder.build();
    this.documentService = documentService;
  }

  public String ask(String question) {
    String systemPrompt = documentService.loadSystemPrompt();
    String context = documentService.loadContext();

    // Simple RAG prompt
    String prompt = """
        %s

        CONTEXT:
        %s

        QUESTION:
        %s
        """
        .formatted(systemPrompt, context, question);

    try {

      return chatClient
          .prompt(prompt)
          .call()
          .content();
    } catch (Exception e) {
      // find root cause message
      Throwable root = e;
      while (root.getCause() != null) {
        root = root.getCause();
      }

      String reason = root.getMessage();
      System.out.println("[GEMINI ERROR] : " + reason);

      return "Sorry, I'm not able to answer right now.";
    }
  }
}