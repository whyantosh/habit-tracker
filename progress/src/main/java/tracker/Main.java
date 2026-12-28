package tracker;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.javalin.Javalin;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class Main {
    public record Habit(int id, String name, boolean completedToday) {}
    public record Progress(int total, int completed, int percent) {}

    public static void main(String[] args) {
        var client = HttpClient.newHttpClient();
        var json = new ObjectMapper();
        var url = System.getenv("HABITS_URL") + "/habits";
        var request = HttpRequest.newBuilder(URI.create(url)).timeout(Duration.ofSeconds(5)).build();
        var app = Javalin.create();
        app.get("/progress", ctx -> {
            var response = client.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println("GET " + url + " -> " + response.statusCode());
            if (response.statusCode() != 200) {
                ctx.status(502);
                return;
            }
            var habits = json.readValue(response.body(), Habit[].class);
            int completed = 0;
            for (var habit : habits) {
                if (habit.completedToday()) completed++;
            }
            int percent = habits.length == 0 ? 0 : completed * 100 / habits.length;
            ctx.json(new Progress(habits.length, completed, percent));
        });
        app.start(Integer.parseInt(System.getenv().getOrDefault("PORT", "8080")));
    }
}
