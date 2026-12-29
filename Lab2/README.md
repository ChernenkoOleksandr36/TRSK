# Expense Tracker — Лабораторна робота №2

Базовий RESTful API для системи обліку витрат із зберіганням даних в оперативній пам'яті (`ConcurrentHashMap`) та колекцією запитів для тестування у форматі **Bruno OpenCollection** (Java 21, Spring Boot 3, Maven, Docker).

## Вимоги до запуску
- **Docker Desktop** (з Docker Compose v2) — для запуску в контейнері
- **JDK 21** та **Maven** (опціонально — для локального запуску або перевірки лінтера)
- API-клієнт **Bruno** — для тестування колекції запитів

## Встановлення та запуск

1. Клонуйте репозиторій та перейдіть у директорію ЛР №2:
   ```bash
   git clone [https://github.com/ChernenkoOleksandr36/TRSK.git](https://github.com/ChernenkoOleksandr36/TRSK.git)
   cd TRSK/Lab2
   ```

2. Запустіть застосунок через Docker Compose:
   ```bash
   docker compose up --build -d
   ```
   *(Або запустіть клас `ExpenseTrackerApplication` безпосередньо з IntelliJ IDEA.)*

3. Після запуску сервер доступний за адресою: `http://localhost:8080`.

4. Зупинка контейнера:
   ```bash
   docker compose down
   ```

## Основні ендпоінти

API реалізує CRUD-операції для сутностей `User`, `Category`, `Record` із дотриманням RESTful-семантики HTTP-статусів (`200 OK`, `201 Created`, `204 No Content`, `400 Bad Request`, `404 Not Found`).

### Користувачі (`User`)
- `GET /users` — отримати список усіх користувачів.
- `GET /user/{user_id}` — отримати користувача за ID.
- `POST /user` — створити користувача (тіло: `{"name": "Oleksandr"}`).
- `DELETE /user/{user_id}` — видалити користувача за ID.

### Категорії витрат (`Category`)
- `GET /category` — отримати список усіх категорій.
- `POST /category` — створити категорію (тіло: `{"name": "Food"}`).
- `DELETE /category/{category_id}` — видалити категорію за ID.

### Записи витрат (`Record`)
- `POST /record` — створити запис витрати (тіло: `{"user_id": 1, "category_id": 1, "amount": 250.50}`). Поле `created_at` (ISO-8601) генерується автоматично.
- `GET /record/{record_id}` — отримати запис за ID.
- `DELETE /record/{record_id}` — видалити запис за ID.
- `GET /record` — фільтрація записів за query-параметрами:
  - `GET /record?user_id=1` — фільтрація за користувачем;
  - `GET /record?category_id=1` — фільтрація за категорією;
  - `GET /record?user_id=1&category_id=1` — комбінована фільтрація;
  - Запит без жодного query-параметра повертає `400 Bad Request` з описовим JSON-повідомленням про помилку.

## Тестування API за допомогою Bruno

У корені репозиторію знаходиться готова колекція запитів у директорії `bruno_collection/`.

1. Відкрийте **Bruno** та натисніть **Open Collection**.
2. Вкажіть шлях до папки `TRSK/bruno_collection/`.
3. У правому верхньому куті оберіть середовище **`Local`** (містить змінну `baseUrl = http://localhost:8080`).
4. Виконайте запити по черзі (`Create User` → `Create Category` → `Create Record` → `Get Records Filtered` → `Get Records No Params (400)`).
