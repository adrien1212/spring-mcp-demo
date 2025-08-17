package fr.adriencaubel.mcpserver.controller.dto;

import java.time.LocalDateTime;

public record CommandResponseModel(Long id, Long clientId, Long articleId, Integer quantity, LocalDateTime createdAt) {
}
