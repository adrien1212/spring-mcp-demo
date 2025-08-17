package fr.adriencaubel.mcpserver.controller;

import fr.adriencaubel.mcpserver.controller.dto.ClientResponseModel;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class ClientTools {
    @Tool(name = "list_clients", description = "Return all clients")
    public java.util.List<ClientResponseModel> listClients() {
        return null;
    }

    @Tool(
            name = "create_client",
            description = "Create a client with firstName, lastName, and birthDate (yyyy-MM-dd)"
    )
    public ClientResponseModel createClient(
            @ToolParam(description = "First name") String firstName,
            @ToolParam(description = "Last name") String lastName,
            @ToolParam(description = "Birth date in yyyy-MM-dd") String birthDate
    ) {
        return null;
    }

    @Tool(
            name = "get_client_by_name",
            description = "Return a single client by firstName and lastName (case-insensitive). Throws if not found."
    )
    public ClientResponseModel getClientByName(
            @ToolParam(description = "First name") String firstName,
            @ToolParam(description = "Last name") String lastName
    ) {
        return new ClientResponseModel(2L, "Adrien", "CAUBEL", LocalDate.of(2000, 01, 01));
    }
}
