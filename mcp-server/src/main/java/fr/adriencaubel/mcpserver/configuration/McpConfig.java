package fr.adriencaubel.mcpserver.configuration;

import fr.adriencaubel.mcpserver.controller.ArticleTools;
import fr.adriencaubel.mcpserver.controller.ClientTools;
import fr.adriencaubel.mcpserver.controller.CommandTools;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpConfig {
  @Bean
  public ToolCallbackProvider createToolCallbackProvider(
      ArticleTools articleTools,
      ClientTools clientTools,
      CommandTools commandTools) {
    return MethodToolCallbackProvider.builder()
        .toolObjects(articleTools, clientTools, commandTools)
        .build();
  }
}
