package tracker;

import io.javalin.Javalin;
import java.util.List;

public class Main {
    public record Habit(int id, String name, boolean completedToday) {}

    public static void main(String[] args) {
        var app = Javalin.create();
        app.get("/habits", ctx -> ctx.json(List.of(
            new Habit(1, "Read 10 pages", false),
            new Habit(2, "Take a walk", true)
        )));
        app.start(Integer.parseInt(System.getenv().getOrDefault("PORT", "8080")));
    }
}
