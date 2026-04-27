# Car Dealership Backend

Бэкенд-часть информационной системы мультибрендового автосалона. Система позволяет управлять автомобилями, запчастями, заказами и тест-драйвами, а также обеспечивает разграничение доступа на основе ролей пользователей.

---

## Стек технологий

- **Java 21**
- **Spring Boot 3.2**
- **Spring Security + OAuth2 Resource Server**
- **Keycloak 25** — аутентификация и авторизация
- **Spring Data JPA + Hibernate**
- **PostgreSQL 16**
- **Liquibase** — миграции базы данных
- **Gradle** — система сборки
- **Lombok + MapStruct**
- **Springdoc OpenAPI (Swagger UI)**
- **Docker / Docker Compose**
- **Testcontainers** — интеграционные тесты

---

## Возможности системы

### Роли пользователей
- **USER** — клиент автосалона: создаёт заказы, просматривает и отменяет только свои заказы, записывается на тест-драйв
- **MANAGER** — менеджер автосалона: видит все заказы, выполняет служебные операции над заказами
- **WAREHOUSE_ADMIN** — администратор склада: управляет автомобилями в наличии, согласовывает заказы со складом
- **ADMIN** — полный доступ ко всем операциям системы

### Автомобили и запчасти
- Просмотр списка автомобилей с фильтрацией по бренду, модели, кузову, типу топлива, мощности двигателя, объёму, типу КПП, приводу, цвету и цене
- Добавление, редактирование и удаление автомобилей и запчастей

### Конфигуратор автомобилей
- Заказ автомобиля с кастомной комплектацией: добавление и замена узлов (колёса, трансмиссия, руль, интерьер и др.)
- Проверка совместимости выбранных компонентов с моделью автомобиля
- Автоматический расчёт итоговой стоимости конфигурации

### Заказы
- Два типа заказов: на автомобиль в наличии и на автомобиль с кастомной комплектацией
- Полный жизненный цикл заказа со статусами: оформлен → согласован → ожидает оплаты → оплачен → готов к выдаче → завершён / отменён
- Менеджер назначается на заказ автоматически
- USER видит только свои заказы, MANAGER и ADMIN видят все

### Тест-драйвы
- Запись клиента на тест-драйв с указанием автомобиля и времени
- Управление заявками на тест-драйв менеджером

### Безопасность
- Аутентификация через Keycloak (JWT токены)
- Авторизация на основе ролей через `@PreAuthorize`
- Проверка владельца заказа: USER может отменить и просмотреть только свой заказ
- Все эндпоинты защищены, Swagger UI доступен без аутентификации

---

## REST API

### Автомобили `/api/cars`
| Метод | Путь | Доступ | Описание |
|-------|------|--------|----------|
| GET | `/api/cars` | Все роли | Список автомобилей с фильтрацией |
| POST | `/api/cars` | MANAGER, ADMIN | Добавить автомобиль |
| PATCH | `/api/cars/{carId}` | MANAGER, ADMIN | Обновить автомобиль |
| DELETE | `/api/cars/{carId}` | MANAGER, ADMIN | Удалить автомобиль |

### Модели автомобилей `/api/car-models`
| Метод | Путь | Доступ | Описание |
|-------|------|--------|----------|
| POST | `/api/car-models` | MANAGER, ADMIN | Добавить модель |
| PATCH | `/api/car-models/{carModelId}` | MANAGER, ADMIN | Обновить модель |
| DELETE | `/api/car-models/{carModelId}` | MANAGER, ADMIN | Удалить модель |

### Запчасти `/api/details`
| Метод | Путь | Доступ | Описание |
|-------|------|--------|----------|
| POST | `/api/details` | MANAGER, ADMIN | Добавить запчасть |
| PATCH | `/api/details/{detailId}` | MANAGER, ADMIN | Обновить запчасть |
| DELETE | `/api/details/{detailId}` | MANAGER, ADMIN | Удалить запчасть |

### Тест-драйвы `/api/test-drives`
| Метод | Путь | Доступ | Описание |
|-------|------|--------|----------|
| GET | `/api/test-drives` | MANAGER, ADMIN | Список заявок |
| POST | `/api/test-drives` | USER, MANAGER, ADMIN | Записаться на тест-драйв |
| PUT | `/api/test-drives/{testDriveId}` | MANAGER, ADMIN | Обновить заявку |
| DELETE | `/api/test-drives/{testDriveId}` | MANAGER, ADMIN | Удалить заявку |

### Заказы на автомобиль с комплектацией `/api/configured-car-purchase-orders`
| Метод | Путь | Доступ | Описание |
|-------|------|--------|----------|
| GET | `/api/configured-car-purchase-orders` | Все роли | Список заказов |
| GET | `/api/configured-car-purchase-orders/{orderId}` | MANAGER, ADMIN, USER (только свой) | Заказ по ID |
| POST | `/api/configured-car-purchase-orders` | USER | Создать заказ |
| PATCH | `/{id}/approve-by-warehouse` | WAREHOUSE_ADMIN, ADMIN | Согласовать складом |
| PATCH | `/{id}/pending-payment` | MANAGER, ADMIN | Перевести в ожидание оплаты |
| PATCH | `/{id}/pay` | MANAGER, ADMIN | Отметить как оплаченный |
| PATCH | `/{id}/ready` | MANAGER, ADMIN | Готов к выдаче |
| PATCH | `/{id}/pending-delivery` | MANAGER, ADMIN | Ожидает доставки |
| PATCH | `/{id}/complete` | MANAGER, ADMIN | Завершить заказ |
| PATCH | `/{id}/cancel` | MANAGER, ADMIN, USER (только свой) | Отменить заказ |

### Заказы на автомобиль в наличии `/api/in-stock-car-purchase-orders`
| Метод | Путь | Доступ | Описание |
|-------|------|--------|----------|
| GET | `/api/in-stock-car-purchase-orders/cars-in-stock` | Все роли | Автомобили в наличии |
| POST | `/api/in-stock-car-purchase-orders/cars-in-stock/{carId}` | WAREHOUSE_ADMIN, ADMIN | Добавить авто в наличие |
| DELETE | `/api/in-stock-car-purchase-orders/cars-in-stock/{carId}` | WAREHOUSE_ADMIN, ADMIN | Убрать авто из наличия |
| GET | `/api/in-stock-car-purchase-orders` | Все роли | Список заказов |
| GET | `/api/in-stock-car-purchase-orders/{orderId}` | MANAGER, ADMIN, USER (только свой) | Заказ по ID |
| POST | `/api/in-stock-car-purchase-orders` | USER, ADMIN | Создать заказ |
| PATCH | `/{id}/approve` | MANAGER, ADMIN | Согласовать менеджером |
| PATCH | `/{id}/pending-payment` | MANAGER, ADMIN | Перевести в ожидание оплаты |
| PATCH | `/{id}/pay` | MANAGER, ADMIN | Отметить как оплаченный |
| PATCH | `/{id}/ready-for-pick-up` | MANAGER, ADMIN | Готов к выдаче |
| PATCH | `/{id}/complete` | MANAGER, ADMIN | Завершить заказ |
| PATCH | `/{id}/cancel` | MANAGER, ADMIN, USER (только свой) | Отменить заказ |

---

## Запуск

### Требования
- Docker и Docker Compose
- Java 21
- Gradle

### Запуск инфраструктуры
```bash
cd docker
docker compose up -d
```

Поднимаются три контейнера:
- **PostgreSQL** — база данных приложения
- **PostgreSQL** — база данных Keycloak
- **Keycloak** — сервер аутентификации (realm и роли импортируются автоматически)

### Запуск приложения
```bash
./gradlew bootRun
```

Приложение запускается на порту `8080`.

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- Keycloak Admin Console: `http://localhost:8081` (admin / admin)

## Тесты

Интеграционные тесты реализованы с использованием **Testcontainers** — PostgreSQL и Keycloak поднимаются автоматически в Docker-контейнерах во время запуска тестов.

### Что покрывают тесты
- **MigrationIT** — корректность выполнения миграций Liquibase: наличие всех таблиц, структура колонок
- **JpaRepositoryIT** — работа JPA-репозиториев: сохранение, поиск, связи между сущностями
- **RestApiIT** — REST API с реальной JWT-аутентификацией: проверка ролевой модели (403 для недостаточных прав, 401 без токена, 201 при успешном создании)
- **PostgresIT** — подключение к базе данных

### Запуск тестов
```bash
./gradlew integrationTest
```