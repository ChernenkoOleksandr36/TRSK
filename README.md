# Технології розроблення серверних компонентів (КПІ)

Наскрізний проєкт: **«Трекер витрат» (Expense Tracker)** — Java 21, Spring Boot 3, Maven, Docker, GitHub Actions CI, Bruno OpenCollection.

## Лабораторні роботи
- [Лабораторна робота №1](./Lab1/README.md) — Healthcheck API (`/healthz/live`, `/healthz/ready`), мультистадійний Docker, Docker Compose, GitHub Actions CI.
- [Лабораторна робота №2](./Lab2/README.md) — RESTful API (In-Memory) для `User`, `Category`, `Record`, валідація query-параметрів, колекція запитів у [`bruno_collection/`](./bruno_collection/).

## Швидкий запуск (ЛР №2)
```bash
cd Lab2
docker compose up --build -d
```
Детальні інструкції та опис ендпоінтів дивіться у [Lab2/README.md](./Lab2/README.md).
