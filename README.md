# Модуль 19 · Spring Web

JDK 21. Запуск из IntelliJ IDEA: `course.web.Application`. Запуск через Gradle: `./gradlew bootRun`.
Режим разработки использует Spring Boot DevTools. По умолчанию сервер слушает `127.0.0.1:8080`.

| Метод | Путь | Результат |
| --- | --- | --- |
| GET | `/save` | Учебный объект пользователя |
| POST | `/save` | Принимает JSON `{"name":"Иван","age":22}` |
| POST | `/greet?name=Иван` | Приветствие |
| GET | `/showtime` | Текущее время с часовым поясом сервера |
| GET | `/employees/42` | Значение переменной маршрута |
| GET | `/employees?name=Ivan&sername=Ivanov` | JSON сотрудника. Параметр запроса `sername` соответствует условию, в JSON поле `surname` |

Теоретические ответы находятся в `src/main/java/easy/questions`.
