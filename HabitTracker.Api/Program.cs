using Microsoft.EntityFrameworkCore;

var builder = WebApplication.CreateBuilder(args);

var connectionString = builder.Configuration["CONNECTION_STRING"] ?? throw new InvalidOperationException("CONNECTION_STRING не задан в docker-compose.yml");

builder.Services.AddDbContext<HabitDbContext>(options => options.UseNpgsql(connectionString));

var app = builder.Build();

await using (var scope = app.Services.CreateAsyncScope()){
    var db = scope.ServiceProvider.GetRequiredService<HabitDbContext>();
    await db.Database.EnsureCreatedAsync();
}

app.MapGet("/habits", async (HabitDbContext db) => await db.Habits.AsNoTracking().OrderBy(habit => habit.Id).ToListAsync());

app.MapGet("/habits/{id:int}", async (int id, HabitDbContext db) => {
    var habit = await db.Habits.FindAsync(id);
    return habit is null ? Results.NotFound() : Results.Ok(habit);
});

app.MapPost("/habits", async (HabitInput input, HabitDbContext db) => {
    if (string.IsNullOrWhiteSpace(input.Name))
        return Results.BadRequest(new { error = "Не указано название привычки" });
    
    var habit = new Habit{
        Name = input.Name.Trim(),
        CompletedToday = input.CompletedToday
    };
    db.Habits.Add(habit);
    await db.SaveChangesAsync();
    return Results.Created($"/habits/{habit.Id}", habit);
});

app.MapPut("/habits/{id:int}", async (int id, HabitInput input, HabitDbContext db) => {
    if (string.IsNullOrWhiteSpace(input.Name))
        return Results.BadRequest(new { error = "Не указано название привычки" });

    var habit = await db.Habits.FindAsync(id);
    if (habit is null)
        return Results.NotFound();

    habit.Name = input.Name.Trim();
    habit.CompletedToday = input.CompletedToday;
    await db.SaveChangesAsync();

    return Results.Ok(habit);
});

app.MapDelete("/habits/{id:int}", async (int id, HabitDbContext db) => {
    var habit = await db.Habits.FindAsync(id);
    if (habit is null) return Results.NotFound();

    db.Habits.Remove(habit);
    await db.SaveChangesAsync();
    return Results.NoContent();
});

app.Run();

record HabitInput(string? Name, bool CompletedToday);

class Habit {
    public int Id { get; set; }
    public string Name { get; set; } = "";
    public bool CompletedToday { get; set; }
}

class HabitDbContext(DbContextOptions<HabitDbContext> options) : DbContext(options) {
    public DbSet<Habit> Habits => Set<Habit>();
}