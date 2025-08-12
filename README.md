# Autotesting Java Basics

**Описание**  
Набор автотестов для изучения основ автоматизации UI в Java с использованием Selenium WebDriver.

**Технологии**  
- Java 11+  
- Selenium WebDriver  
- JUnit 
- Maven  
- Allure Reports для визуальной отчётности

**Структура проекта**  
- `src/main/java` — Page Object'ы и вспомогательные классы  
- `src/test/java` — тестовые сценарии  
- `pom.xml` — зависимости и команды сборки

**Запуск тестов**  
```bash
git clone https://github.com/GorEdvard/Autotesting-Java-Basics.git
cd Autotesting-Java-Basics
mvn clean test
