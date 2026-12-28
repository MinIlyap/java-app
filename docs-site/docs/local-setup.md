---
title: Локальный запуск
---

Для запуска нужны JDK 17, Maven и PostgreSQL. Создай базу `shopapi` и пользователя PostgreSQL с правами на создание таблиц в этой базе.

## Настройка подключения

ShopAPI читает три переменные окружения.

| Переменная    | Значение                                                        |
|---------------|-----------------------------------------------------------------|
| `DB_URL`      | JDBC-адрес, например `jdbc:postgresql://localhost:5432/shopapi` |
| `DB_USER`     | Имя пользователя PostgreSQL                                     |
| `DB_PASSWORD` | Пароль пользователя PostgreSQL                                  |

Пример заполнения переменных в PowerShell.

```powershell
$env:DB_URL = 'jdbc:postgresql://localhost:5432/shopapi'
$env:DB_USER = 'shopapi'
$env:DB_PASSWORD = 'replace-with-your-local-password'
```

## Запуск приложения

Запусти Spring Boot из корня репозитория.

```bash
mvn spring-boot:run
```

Открой [Swagger UI](http://localhost:8080/swagger-ui/index.html) или проверь API пробным GET-запросом.

```bash
curl http://localhost:8080/api/laptops
```

## Сборка и тесты

Команда сборки сохраняет JAR в папку `target/`.

```bash
mvn -DskipTests clean package
```

Эта команда запускает unit-тесты без подключения к PostgreSQL.

```bash
mvn '-Dtest=*UnitTest' test
```

Интеграционный тест Spring Boot использует параметры подключения, указанные выше.
