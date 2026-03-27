# SkillSwap – Peer-to-Peer Skill Exchange Platform

A full-stack Java web application built with Spring Boot, Thymeleaf, Spring Security, JPA, and H2 Database.

## 🚀 Quick Start (Just Run It!)

### Prerequisites
- **Java 17+** → Download: https://adoptium.net
- **Maven 3.8+** → Download: https://maven.apache.org/install.html

### Run in 2 steps:
```bash
# Step 1: Navigate to project folder
cd skillswap

# Step 2: Run!
mvn spring-boot:run
```

### Open your browser:
- **App** → http://localhost:8080
- **H2 Database Console** → http://localhost:8080/h2-console

---

## 🔑 Demo Login Accounts

| Username | Password    | Description |
|----------|-------------|-------------|
| alice    | password123 | Full-stack developer |
| bob      | password123 | Graphic designer |
| priya    | password123 | Data scientist |
| james    | password123 | Guitar teacher |
| sarah    | password123 | Yoga instructor |

---

## 📁 Project Structure

```
skillswap/
├── pom.xml                          # Maven dependencies
├── src/main/java/com/skillswap/
│   ├── SkillSwapApplication.java   # Main entry point
│   ├── config/
│   │   ├── SecurityConfig.java     # Spring Security config
│   │   └── DataInitializer.java    # Sample data seeder
│   ├── model/
│   │   ├── User.java               # User entity
│   │   ├── Skill.java              # Skill entity
│   │   └── SwapRequest.java        # Swap request entity
│   ├── repository/
│   │   ├── UserRepository.java
│   │   ├── SkillRepository.java
│   │   └── SwapRequestRepository.java
│   ├── service/
│   │   ├── UserService.java
│   │   ├── SkillService.java
│   │   ├── SwapService.java
│   │   └── CustomUserDetailsService.java
│   └── controller/
│       ├── HomeController.java
│       ├── AuthController.java
│       ├── DashboardController.java
│       ├── BrowseController.java
│       ├── ProfileController.java
│       └── SwapController.java
├── src/main/resources/
│   ├── application.properties       # App config (H2 DB)
│   ├── templates/                   # Thymeleaf HTML templates
│   │   ├── index.html              # Landing page
│   │   ├── login.html
│   │   ├── register.html
│   │   ├── dashboard.html
│   │   ├── browse.html
│   │   ├── profile.html
│   │   ├── edit-profile.html
│   │   ├── add-skill.html
│   │   ├── swaps.html
│   │   └── fragments/nav.html
│   └── static/
│       ├── css/style.css
│       └── js/main.js
```

## 🛠 Tech Stack

| Layer      | Technology              |
|------------|-------------------------|
| Backend    | Java 21, Spring Boot 3  |
| Security   | Spring Security + BCrypt |
| Frontend   | Thymeleaf, Bootstrap 5  |
| Database   | H2 (in-memory)          |
| ORM        | Spring Data JPA / Hibernate |
| Build      | Maven                   |

## 🌟 Features

- ✅ User registration & login (Spring Security)
- ✅ JWT-style form-based authentication
- ✅ User profiles with avatar, bio, location
- ✅ Add/delete skills (offer or want)
- ✅ Browse all users with search & category filter
- ✅ Send/accept/reject/complete swap requests
- ✅ Dashboard with stats, recent swaps, suggestions
- ✅ H2 in-memory database (no setup needed!)
- ✅ Pre-loaded sample data (6 users, 30+ skills)

## 🔄 To Use MySQL Instead of H2

Edit `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/skillswapdb
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.datasource.driverClassName=com.mysql.cj.jdbc.Driver
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
```

Add to pom.xml:
```xml
<dependency>
  <groupId>com.mysql</groupId>
  <artifactId>mysql-connector-j</artifactId>
  <scope>runtime</scope>
</dependency>
```
