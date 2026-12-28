package tracker;

import io.javalin.Javalin;
import io.javalin.http.BadRequestResponse;
import io.javalin.http.Context;
import io.javalin.http.NotFoundResponse;

public class Main {
    public record Habit(int id, String name, boolean completedToday) {}

    static Habit input(Context ctx) {
        var habit = ctx.bodyAsClass(Habit.class);
        if (habit == null || habit.name() == null || habit.name().isBlank()) {
            throw new BadRequestResponse("Введите название привычки");
        }
        return new Habit(0, habit.name().strip(), habit.completedToday());
    }

    static int id(Context ctx) {
        return ctx.pathParamAsClass("id", Integer.class).get();
    }

    public static void main(String[] args) throws Exception {
        var store = new HabitStore();
        store.init();
        var app = Javalin.create();
        app.get("/habits", ctx -> ctx.json(store.all()));
        app.get("/habits/{id}", ctx -> ctx.json(store.find(id(ctx))));
        app.post("/habits", ctx -> {
            var habit = store.create(input(ctx));
            ctx.header("Location", "/habits/" + habit.id()).status(201).json(habit);
        });
        app.put("/habits/{id}", ctx -> ctx.json(store.update(id(ctx), input(ctx))));
        app.delete("/habits/{id}", ctx -> {
            if (!store.delete(id(ctx))) throw new NotFoundResponse();
            ctx.status(204);
        });
        app.after(ctx -> System.out.println(ctx.method() + " " + ctx.path() + " " + ctx.status()));
        app.start(Integer.parseInt(System.getenv().getOrDefault("PORT", "8080")));
    }
}
