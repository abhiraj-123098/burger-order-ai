# Burger Order AI Assistant — Spring AI ChatClient

This Spring Boot project exposes existing in-memory burger-order APIs and a placeholder AI endpoint.
Your task is to enable the Spring AI 1.1.8 starter for application runtime and implement `BurgerAIService.askAI(String)` with
`ChatClient`.

## HackerRank runtime

The RAG (SpringBoot) workspace supplies the following environment variables automatically:

```properties
spring.ai.openai.api-key=${OPENAI_API_KEY}
spring.ai.openai.base-url=${OPENAI_BASE_URL}
spring.ai.openai.chat.completions-path=/chat/completions
spring.ai.openai.chat.options.model=${OPENAI_MODEL:gpt-4o-mini}
```

Never hard-code or print these values. Run the application with `bash run.sh` and use port 8000.
Run the visible regression tests with `bash tests.sh`.

## Optional local Ollama reference

Ollama is for local development only and is not the HackerRank execution path. Install Ollama,
pull `llama3.2`, add the Spring AI Ollama starter dependency at version 1.1.8, and start with:

```bash
ollama pull llama3.2
SPRING_PROFILES_ACTIVE=ollama mvn spring-boot:run
```

The optional profile is in `src/main/resources/application-ollama.properties`. Do not commit local
credentials or replace the HackerRank OpenAI-compatible configuration with Ollama settings.
