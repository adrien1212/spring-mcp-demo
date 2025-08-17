package fr.adriencaubel.mcpserver.controller;

import fr.adriencaubel.mcpserver.controller.dto.CommandResponseModel;
import fr.adriencaubel.mcpserver.controller.dto.CreateCommandRequest;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class CommandTools {
    @Tool(
            name = "create_command",
            description = "Create a command with clientId, articleId, and quantity (>=1)."
    )
    public CommandResponseModel createCommand(
            @ToolParam(description = "Client ID from get_client_by_name") Long clientId,
            @ToolParam(description = "Article ID from get_article_by_title") Long articleId,
            @ToolParam(description = "Quantity (defaults to 1 if not specified)") Integer quantity
    ) {
        if (quantity == null) quantity = 1;

        // Your business logic here
        return new CommandResponseModel(100L, clientId, articleId, quantity, LocalDateTime.now());
    }
}
