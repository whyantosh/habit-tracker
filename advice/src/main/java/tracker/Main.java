package tracker;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.javalin.Javalin;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class Main {
    public record Progress(int total, int completed, int percent) {}
    public record Advice(int remaining, String message) {}

    public static void main(String[] args) {
        var client = HttpClient.newHttpClient();
        var json = new ObjectMapper();
        var url = System.getenv("PROGRESS_URL") + "/progress";
        var request = HttpRequest.newBuilder(URI.create(url)).timeout(Duration.ofSeconds(8)).build();
        var app = Javalin.create();
        app.get("/advice", ctx -> {
            var response = client.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println("GET " + url + " -> " + response.statusCode());
            if (response.statusCode() != 200) {
                ctx.status(502);
                return;
            }
            var progress = json.readValue(response.body(), Progress.class);
            int remaining = progress.total() - progress.completed();
            String message = "Осталось выполнить: " + remaining + ". Начните с самой простой привычки.";
            if (progress.total() == 0) message = "Добавьте первую привычку";
            else if (remaining == 0) message = "Все привычки выполнены!";
            ctx.json(new Advice(remaining, message));
        });
        app.start(Integer.parseInt(System.getenv().getOrDefault("PORT", "8080")));
    }
}
