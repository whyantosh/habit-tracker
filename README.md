# Habit Tracker · КТ 3. Контейнер

Демонстрационный API на Java 21 и Javalin возвращает две привычки с отметкой о выполнении. Данные заданы в программе. База появится в [КТ 4](https://github.com/whyantosh/habit-tracker/tree/kt-compose).

## Запуск в PowerShell

Нужен Docker с Linux-контейнерами. Maven компилирует код в первом этапе Dockerfile. Во второй этап попадают JRE, классы и библиотеки.

```powershell
docker build -t habit-tracker:kt3 .
docker run -d --name habit-kt3 -p 127.0.0.1:8083:8080 habit-tracker:kt3
docker ps --filter name=habit-kt3
curl.exe http://127.0.0.1:8083/habits
docker logs habit-kt3
```

[Ответ GET /habits](evidence/api-response.txt) · [Контейнер](evidence/docker-ps.txt) · [Логи](evidence/docker-logs.txt)

Для остановки и удаления демонстрационного контейнера выполните `docker rm -f habit-kt3`.
