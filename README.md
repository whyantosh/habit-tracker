# Habit Tracker · КТ 4. Docker Compose

Java 21, Maven, Javalin и JDBC. Сервис api выполняет CRUD для привычек. Сервис db хранит таблицу Habits в PostgreSQL 16. Контейнеры общаются по адресу db:5432, данные остаются в томе db_data. Проект habit-kt4 изолирован от финального проекта. Порт можно задать через APP_PORT, пароль при создании базы через DB_PASSWORD.

## Запуск и проверка в PowerShell

```powershell
docker compose up -d --build --wait
docker compose ps
$url = 'http://127.0.0.1:8084/habits'
$habit = '{"name":"Read 10 pages","completedToday":false}' | curl.exe -fsS --json '@-' $url | ConvertFrom-Json
$id = $habit.id
curl.exe $url
'{"name":"Read 15 pages","completedToday":true}' | curl.exe -fsS -X PUT --json '@-' "$url/$id"
docker compose logs --tail 10 api db
docker compose down
docker compose up -d --wait
curl.exe "$url/$id"
curl.exe -i -X DELETE "$url/$id"
curl.exe -i "$url/$id"
docker compose down
```

После перезапуска у записи тот же id, название Read 15 pages и отметка true. После удаления API возвращает 204, повторное чтение даёт 404.

[Вывод команд](evidence/compose/verification.txt) · [КТ 3](https://github.com/whyantosh/habit-tracker/tree/main) · [Финальный проект](https://github.com/whyantosh/habit-tracker/tree/final-project)
