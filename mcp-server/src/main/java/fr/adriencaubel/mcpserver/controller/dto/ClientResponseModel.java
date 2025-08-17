package fr.adriencaubel.mcpserver.controller.dto;

import java.time.LocalDate;

public record ClientResponseModel(Long id, String firstName, String lastName, LocalDate birthday) {
}
