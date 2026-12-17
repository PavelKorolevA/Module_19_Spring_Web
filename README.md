# Модуль 19 · Spring Web

JDK 21. Запуск из IntelliJ IDEA: `course.web.Application`. Запуск через Gradle: `./gradlew bootRun`.
Режим разработки использует Spring Boot DevTools. По умолчанию сервер слушает `127.0.0.1:8080`.

## Easy

- [Теория и пропущенные аннотации](src/main/java/course/web/easy/questions)
- [Контроллер пользователя](src/main/java/course/web/easy/user/UserController.java): `GET /save` возвращает учебного пользователя, `POST /save` принимает JSON `{"name":"Иван","age":22}`.

## Middle

- [Приветствие](src/main/java/course/web/middle/greeting/GreetingController.java): `POST /greet?name=Иван`.
- [Часы и внедрение зависимостей](src/main/java/course/web/middle/time): `GET /showtime`.
- [Переменная пути](src/main/java/course/web/middle/employee/EmployeePathController.java): `GET /employees/42`.

## Hard

- [Создание объекта сотрудника из параметров](src/main/java/course/web/hard/employee/EmployeeController.java): `GET /employees?name=Ivan&sername=Ivanov`. В запросе используется `sername` из условия, в JSON — поле `surname`.
