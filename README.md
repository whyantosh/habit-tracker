# Habit Tracker

A service for tracking daily habits.
The application helps users build healthy routines.





\## Контрольная точка. Контейнер



В проекте реализован API для отслеживания привычек

GET /habits возвращает демонстрационный список привычек и показывает, какие из них выполнены сегодня



\### Сборка Docker-образа



```cmd

docker build -t habit-tracker .

```



\### Запуск контейнера



```cmd

docker run -d --name habit-tracker -p 8080:8080 habit-tracker

```



\### Проверка работающего контейнера



```cmd

docker ps

```



\### Проверка API



```cmd

curl.exe http://localhost:8080/habits

```



\### Просмотр логов



```cmd

docker logs habit-tracker

```



\### Результаты проверки



\- \[Список контейнеров](evidence/docker-ps.txt)

\- \[Ответ API](evidence/habits.txt)

\- \[Логи контейнера](evidence/docker-logs.txt)



