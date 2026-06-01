import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class OllamaRawDemo {

    public static void main(String[] args) throws Exception {

        HttpClient client = HttpClient.newHttpClient();

        String requestBody = """
            {
              "model": "llama3.1:8b",
              "prompt": "In 2 sentences, why should companies own their AI stack?",
              "stream": false
            }
            """;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:11434/api/generate"))
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .header("Content-Type", "application/json")
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        System.out.println(response.body());
    }
}
