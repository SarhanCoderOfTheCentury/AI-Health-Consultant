import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class AIHelper {
    private static final String API_KEY = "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"; // 🔒 Replace with yours
    private static final String ENDPOINT = "https://openrouter.ai/api/v1/chat/completions";

    public static String getAdvice(String symptoms) {
        try {
            JsonArray messages = new JsonArray();
            JsonObject msg = new JsonObject();
            msg.addProperty("role", "user");
            msg.addProperty("content", "Give simple medical advice for: " + symptoms +
                    "Keep it casual and avoid bold formatting. Give output in the form Symptoms:(Rewrite symptoms in more clear way) below write Advice:(The advice you want to give)");
                    messages.add(msg);

            JsonObject body = new JsonObject();
            body.addProperty("model", "deepseek/deepseek-r1:free");
            body.add("messages", messages);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(ENDPOINT))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + API_KEY)
                    .header("HTTP-Referer", "https://your-app.com")
                    .header("X-Title", "HospitalSystemAI")
                    .POST(HttpRequest.BodyPublishers.ofString(body.toString()))
                    .build();

            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();
            return json.getAsJsonArray("choices")
                    .get(0).getAsJsonObject()
                    .getAsJsonObject("message")
                    .get("content").getAsString().trim();

        } catch (Exception e) {
            return "❌ Could not get advice from AI.";
        }

    }
}

