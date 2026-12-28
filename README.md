# Habit Tracker

Трекер ежедневных привычек на Java 21 и Javalin. Можно добавить привычку, отметить её выполнение и посмотреть прогресс за день.

NGINX направляет запросы к трём сервисам. `habits` хранит привычки в PostgreSQL, `progress` считает процент выполненных, а `advice` подсказывает, сколько осталось. Схема C4 лежит в папке `docs`.

## Запуск

В папке проекта при запущенном Docker Desktop выполните

```sh
docker compose up -d --build --wait
docker compose ps
```

## Проверка в PowerShell

```powershell
$api = '127.0.0.1:8080'
$habit = '{"name":"Read","completedToday":false}' | curl.exe --json '@-' "$api/habits" | ConvertFrom-Json
curl.exe "$api/progress"
'{"name":"Read","completedToday":true}' | curl.exe -X PUT --json '@-' "$api/habits/$($habit.id)"
curl.exe "$api/progress"
curl.exe "$api/advice"
```

На пустой базе прогресс изменится с 0 до 100%. Для остановки выполните `docker compose down`. Данные останутся в томе `db_data`.
