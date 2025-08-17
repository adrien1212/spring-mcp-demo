package fr.adriencaubel.mcpclient.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class McpClientController {

  @Autowired ChatClient chatClient;

  @PostMapping("/chat")
  public String tool(@RequestBody Request message) {
    System.out.println("Received message: " + message.message);


    var prompt = new Prompt(
            new SystemMessage("""
       You are a tool-using assistant. If the user gives a client name or article title,
       first call get_client_by_name and get_article_by_title to resolve IDs.
       Then call create_command with those IDs. If data is missing (e.g., last name),
        ask a concise follow-up. Never invent IDs.
  """),
            new UserMessage(message.message)
    );

    var response = chatClient.prompt(prompt).call().content();
    System.out.println("Response " + response);
    return response.toString();
  }
}
