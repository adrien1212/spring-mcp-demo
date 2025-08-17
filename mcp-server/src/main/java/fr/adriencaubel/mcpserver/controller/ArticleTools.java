package fr.adriencaubel.mcpserver.controller;

import fr.adriencaubel.mcpserver.controller.dto.ArticleResponseModel;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class ArticleTools {
    @Tool(name = "get_article_by_title", description = "Retrieve a single article by its title (case-insensitive)")
    public ArticleResponseModel getArticleByTitle(@ToolParam(description = "Article title") String title) {
        return new ArticleResponseModel(1L, "Pelle");
    }
}
