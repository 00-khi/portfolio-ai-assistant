package com.khiancarasicas.portfolio_ai_assistant.service;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.nio.file.Files;

@Service
public class DocumentService {

  public String loadContext() {
    return readFile("data/about-me.txt");
  }

  public String loadSystemPrompt() {
    return readFile("data/system-prompt.txt");
  }

  private String readFile(String path) {
    try {
      var resource = new ClassPathResource(path);
      return Files.readString(resource.getFile().toPath());
    } catch (Exception e) {
      throw new RuntimeException("Failed to load file: " + path, e);
    }
  }
}