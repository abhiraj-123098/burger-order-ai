package com.hackerrank.burger.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
public class OrderAiClient {

  private final ChatClient chatClient;

  /*
   * Requirement 1:
   * TODO:
   * - Initialize the ChatClient using the provided ChatClient.Builder.
   */
  public OrderAiClient(
      ChatClient.Builder chatClientBuilder) {

    this.chatClient = chatClientBuilder.build();
  }

  /*
   * Requirement 2:
   * TODOS:
   * - Use ChatClient to create and send a prompt to the AI model.
   * - Set the provided basicPrompt as the system prompt.
   * - Add the provided orderContext to the user prompt using a prompt parameter.
   * - Invoke the AI model and return the generated response content.
   */
  public String generate(
      String basicPrompt,
      String orderContext) {

    return chatClient.prompt()
        .system(basicPrompt)
        .user(user -> user
            .text("Order context:\n{orderContext}")
            .param("orderContext", orderContext))
        .call()
        .content();
  }
}
