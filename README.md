
# Spring MCP Server and Client

> Related article : 
> - [https://blog.adriencaubel.fr/posts/mcp/spring_mcp/](https://blog.adriencaubel.fr/posts/mcp/spring_mcp/)

This project demonstrates how to implement both a **Model Context Protocol (MCP) Server** and **Client** using **Spring Boot**.  
MCP provides a standard way for AI apps and agents to interact with external systems—databases, APIs, or files—without custom integrations.

## 📦 Requirements
- [Ollama](https://ollama.com/download) installed and running locally
- Pulled LLM model (`ollama pull mistral` or `ollama pull llama3.1`)


## ⚙️ Setup
1. Run ollama
2. Run mcp-server
3. Run mcp-client

## 📝 Example Usage
### Create a new Client
```
curl -X POST http://localhost:8080/chat \
  -H "Content-Type: application/json" \
  -d '{"message":"Create client John Doe born 1990-01-01"}'
```

### Create a new command (multi-step tool calls)
```
curl -X POST http://localhost:8080/chat \
  -H "Content-Type: application/json" \
  -d '{"message":"create new command with client Adrien CAUBEL and article Pelle"}'
```

The assistant will:
- Get the client ID by name.
- Get the article ID by title.
- Create the command.

## 📚 Documentation
[Spring AI MCP Overview](https://docs.spring.io/spring-ai/reference/api/mcp/mcp-overview.html)