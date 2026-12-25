var builder = WebApplication.CreateBuilder(args);
var app = builder.Build();

app.MapGet("/habits", () => new[] {
    new { id = 1, name = "Read 10 pages", completedToday = false },
    new { id = 2, name = "Take a walk", completedToday = true }
});

app.Run();