package org.sai;

import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.SystemMessage;

interface IntelligenceLayer {

    @SystemMessage("You are a Java expert. Be concise. Max 3 sentences.")
    String explain(String concept);

    @SystemMessage("You are a code reviewer. Find bugs and suggest fixes.")
    String review(String code);
}

public class LangChain4jDemo {

    public static void main(String[] args) {

        OllamaChatModel model = OllamaChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("llama3.1:8b")
                .temperature(0.3)
                .build();

        // Step 3: Create the service — pure Java interface!
        IntelligenceLayer ai = AiServices.builder(IntelligenceLayer.class)
                .chatLanguageModel(model)
                .build();

        // Step 4: Use it like any Java service
        String explanation = ai.explain("What is a NullPointerException?");
        System.out.println("📖 Explanation:\n" + explanation);

        String buggyCode = """
            public String getLength(String s) {
                return String.valueOf(s.length());
            }
            """;

        String review = ai.review(buggyCode);
        System.out.println("\n🔍 Code Review:\n" + review);
    }
}
