# Learning Platform - Учебная платформа на Spring Boot

## Описание проекта

учебная платформа на Spring Boot с использованием Hibernate/JPA и PostgreSQL. 
Проект демонстрирует работу с ORM, различные типы связей между сущностями, проблемы ленивой загрузки (Lazy Loading) и способы их решения.

## Стек

- **Java**: 17+
- **Spring Boot**: 3.2.0
- **Spring Data JPA**: для работы с базой данных
- **Hibernate**: ORM framework
- **PostgreSQL**: 14+ (основная база данных)
- **H2**: для тестирования
- **Lombok**: для уменьшения boilerplate кода
- **Maven**: система сборки
- **JUnit 5**: для тестирования

## Архитектура проекта

### Основные сущности:

1. **User** - пользователи системы (студенты, преподаватели, администраторы)
2. **Profile** - профиль пользователя с дополнительной информацией
3. **Category** - категории курсов
4. **Course** - учебные курсы
5. **Tag** - теги для курсов
6. **Enrollment** - записи студентов на курсы
7. **Module** - модули внутри курса
8. **Lesson** - уроки внутри модуля
9. **Assignment** - домашние задания
10. **Submission** - решения заданий студентами
11. **Quiz** - тесты/викторины
12. **Question** - вопросы в тестах
13. **AnswerOption** - варианты ответов на вопросы
14. **QuizSubmission** - результаты прохождения тестов
15. **CourseReview** - отзывы на курсы

### Типы связей:

- **One-to-One**: User ↔ Profile
- **One-to-Many**: Course → Module, Module → Lesson, Lesson → Assignment
- **Many-to-One**: Course → Teacher (User), Course → Category
- **Many-to-Many**: Course ↔ Tag (через join таблицу)

## 📥 Установка и настройка

### Шаг 1: Установка необходимого ПО

### Шаг 2: Настройка базы данных

#### 2.1. Создайте базу данных

Откройте терминал PostgreSQL:
Выполните команды:
```sql
CREATE DATABASE learning_platform;
```

Выход из psql:
```sql
\q
```

#### 2.2. Проверьте параметры подключения

Убедитесь, что PostgreSQL запущен на порту **5432** (по умолчанию).

### Шаг 3: Клонирование и настройка проекта

#### 3.1. Клонируйте или создайте проект

Если у вас есть все файлы, перейдите в директорию проекта:
```bash
cd learning-platform
```

#### 3.2. Настройте application.properties

Откройте файл `src/main/resources/application.properties` и измените параметры подключения:
```properties
# Укажите ваш пароль от PostgreSQL
spring.datasource.password=ВАШ_ПАРОЛЬ

# Если используете другой порт или хост
spring.datasource.url=jdbc:postgresql://localhost:5432/learning_platform
spring.datasource.username=postgres
```

### Шаг 4: Установка зависимостей
```bash
# Используйте Maven Wrapper (рекомендуется)
./mvnw clean install

# Или обычный Maven
mvn clean install
```

## 🚀 Запуск приложения

### Вариант 1: Через IntelliJ IDEA (рекомендуется)

1. Откройте проект в IntelliJ IDEA: `File → Open → выберите папку проекта`
2. Подождите, пока Maven загрузит зависимости
3. Включите Lombok:
    - `File → Settings → Plugins → установите Lombok`
    - `File → Settings → Build, Execution, Deployment → Compiler → Annotation Processors`
    - Поставьте галочку `Enable annotation processing`
4. Найдите класс `LearningPlatformApplication.java`
5. Нажмите правую кнопку мыши → `Run 'LearningPlatformApplication'`
6. Или нажмите `Shift + F10`

### Вариант 2: Через командную строку
```bash
# С Maven Wrapper
./mvnw spring-boot:run

# Или с обычным Maven
mvn spring-boot:run
```

### Вариант 3: Запуск JAR файла
```bash
# Сначала соберите проект
./mvnw clean package

# Затем запустите JAR
java -jar target/learning-platform-0.0.1-SNAPSHOT.jar
```

## ✅ Проверка работоспособности

После запуска в логах вы должны увидеть:
```
Started LearningPlatformApplication in X.XXX seconds
Data initialization completed successfully!
```

Приложение доступно по адресу: **http://localhost:8080**

## 📡 API Endpoints

### 1. Управление пользователями

#### Получить всех пользователей
```http
GET http://localhost:8080/api/users
```

#### Получить пользователя по ID
```http
GET http://localhost:8080/api/users/1
```

#### Создать пользователя
```http
POST http://localhost:8080/api/users
Content-Type: application/json

{
  "name": "Иван Иванов",
  "email": "ivan@example.com",
  "role": "STUDENT",
  "password": "password123"
}
```

#### Получить пользователей по роли
```http
GET http://localhost:8080/api/users/role/STUDENT
GET http://localhost:8080/api/users/role/TEACHER
GET http://localhost:8080/api/users/role/ADMIN
```

#### Обновить пользователя
```http
PUT http://localhost:8080/api/users/1
Content-Type: application/json

{
  "name": "Иван Петров",
  "email": "ivan.petrov@example.com"
}
```

#### Удалить пользователя
```http
DELETE http://localhost:8080/api/users/1
```

### 2. Управление курсами

#### Получить все курсы
```http
GET http://localhost:8080/api/courses
```

#### Получить курс по ID
```http
GET http://localhost:8080/api/courses/1
```

#### Получить курс с деталями (преподаватель, категория)
```http
GET http://localhost:8080/api/courses/1/details
```

#### Создать курс
```http
POST http://localhost:8080/api/courses?teacherId=1&categoryId=1
Content-Type: application/json

{
  "title": "Основы Python",
  "description": "Изучение Python с нуля",
  "duration": 45,
  "startDate": "2025-01-01",
  "endDate": "2025-02-15"
}
```

#### Получить курсы преподавателя
```http
GET http://localhost:8080/api/courses/teacher/1
```

#### Обновить курс
```http
PUT http://localhost:8080/api/courses/1
Content-Type: application/json

{
  "title": "Продвинутый Python",
  "description": "Углубленное изучение Python",
  "duration": 60
}
```

#### Удалить курс
```http
DELETE http://localhost:8080/api/courses/1
```

### 3. Управление записями на курсы

#### Записать студента на курс
```http
POST http://localhost:8080/api/enrollments?studentId=1&courseId=1
```

#### Получить запись по ID
```http
GET http://localhost:8080/api/enrollments/1
```

#### Получить все записи студента
```http
GET http://localhost:8080/api/enrollments/student/1
```

#### Получить все записи на курс
```http
GET http://localhost:8080/api/enrollments/course/1
```

#### Обновить статус записи
```http
PATCH http://localhost:8080/api/enrollments/1/status?status=COMPLETED
```

Возможные статусы: `ACTIVE`, `COMPLETED`, `DROPPED`

#### Обновить прогресс обучения
```http
PATCH http://localhost:8080/api/enrollments/1/progress?progress=75.5
```

#### Отписать студента от курса
```http
DELETE http://localhost:8080/api/enrollments/1
```


## 🧪 Тестирование

### Запуск всех тестов
```bash
# Maven Wrapper
./mvnw test

# Обычный Maven
mvn test
```

### Запуск конкретного теста
```bash
# Тест Lazy Loading
./mvnw test -Dtest=LazyLoadingTest

# Тесты репозиториев
./mvnw test -Dtest=UserRepositoryTest
./mvnw test -Dtest=CourseRepositoryTest
./mvnw test -Dtest=EnrollmentRepositoryTest

# Тесты сервисов
./mvnw test -Dtest=CourseServiceTest
```