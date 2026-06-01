package org.sai;

import io.github.ollama4j.OllamaAPI;
import io.github.ollama4j.models.OllamaResult;
import io.github.ollama4j.utils.Options;

import java.util.HashMap;

public class Ollama4jDemo {

    public static void main(String[] args) throws Exception {
        OllamaAPI api = new OllamaAPI("http://localhost:11434");
        api.setRequestTimeoutSeconds(60);
        Options options = new Options(new HashMap<>());

        OllamaResult result = api.generate(
                "llama3.1:8b",
                "List 3 risks of using cloud-only AI in production",
                false,
                options
        );

        System.out.println(result.getResponse());
    }
}
