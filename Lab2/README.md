# Expense Tracker — Лабораторна робота №1

Серверний компонент застосунку **«Трекер витрат»** (Java 21, Spring Boot 3, Maven, Docker, GitHub Actions CI).

## Інструкція запуску застосунку

**Вимоги:**
- Встановлений та запущений **Docker Desktop** (з Docker Compose v2)
- **JDK 21** та **Maven** (опціонально — лише для локальної перевірки лінтера або збірки без Docker)

### 1. Клонування репозиторію

```sh
git clone https://github.com/ChernenkoOleksandr36/TRSK.git
cd TRSK/Lab1
```

### 2. Перевірка коду лінтером (опціонально)

Якщо Maven встановлений локально, можна попередньо перевірити стиль коду через Checkstyle:

```sh
mvn checkstyle:check
```

### 3. Запуск через Docker Compose

Зберіть мультистадійний Docker-образ та підніміть контейнер у фоновому режимі:

```sh
docker compose up --build -d
```

Перевірити статус контейнера:

```sh
docker compose ps
```

### 4. Перевірка роботи API

Після запуску застосунок доступний за адресою `http://localhost:8080`. Перевірити системні ендпоінти можна через браузер, Postman або `curl`:

- **Liveness Probe** — перевірка життєздатності процесу:
  ```sh
  curl -i http://localhost:8080/healthz/live
  ```
  Очікувана відповідь (`200 OK`):
  ```json
  {
    "status": "alive",
    "timestamp": "2026-12-26T13:28:16.303707946Z"
  }
  ```

- **Readiness Probe** — перевірка готовності сервісу приймати трафік:
  ```sh
  curl -i http://localhost:8080/healthz/ready
  ```
  Очікувана відповідь (`200 OK`):
  ```json
  {
    "status": "ready",
    "database": "not_connected_yet",
    "timestamp": "2026-12-26T13:28:23.431789548Z"
  }
  ```

### 5. Зупинка контейнера

Щоб зупинити та видалити контейнер, виконайте:

```sh
docker compose down
```

## CI Pipeline (GitHub Actions)

При кожному `push` або `pull_request` у гілки `main` / `master` автоматично виконуються наступні перевірки для `Lab1`:
1. Статичний аналіз коду (`mvn checkstyle:check`).
2. Збірка Docker-образу (`docker build`).
3. Валідація конфігурації Docker Compose (`docker compose config`).