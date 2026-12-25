# Habit Tracker

A service for tracking daily habits.
The application helps users build healthy routines.





## Контрольная точка. Контейнер



В проекте реализован API для отслеживания привычек

GET /habits возвращает демонстрационный список привычек и показывает, какие из них выполнены сегодня



### Сборка Docker-образа



```cmd

docker build -t habit-tracker .

```



### Запуск контейнера



```cmd

docker run -d --name habit-tracker -p 8080:8080 habit-tracker

```



### Проверка работающего контейнера



```cmd

docker ps

```



### Проверка API



```cmd

curl.exe http://localhost:8080/habits

```



### Просмотр логов



```cmd

docker logs habit-tracker

```

## КТ Compose

Habit Tracker хранит привычки в PostgreSQL. Docker Compose запускает API и базу
отдельными сервисами. API подключается к `db:5432`, а данные хранятся в `db_data`.

### Запуск

```powershell
docker compose up -d --build
docker compose ps
docker compose logs api db
```

### Проверка

API доступен по адресу `http://localhost:8080/habits`.

- `POST /habits` создаёт привычку. Пример JSON: `{"name":"Read 10 pages","completedToday":false}`.
- `GET /habits` возвращает список привычек.
- `PUT /habits/{id}` обновляет привычку. Пример JSON: `{"name":"Read 15 pages","completedToday":true}`.
- `DELETE /habits/{id}` удаляет привычку.

Для проверки хранения обнови привычку, выполни `docker compose down`,
затем `docker compose up -d --wait` и снова запроси `GET /habits/{id}`.
У записи должны сохраниться ID и обновлённые поля.

Результаты проверки: [verification.txt](evidence/compose/verification.txt).