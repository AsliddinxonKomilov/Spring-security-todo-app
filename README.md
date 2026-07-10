# 📋 Spring Todo Manager

Bu loyiha **Spring MVC**, **Spring Security (6.x)**, **Spring Data JPA (Hibernate)** va **Thymeleaf** texnologiyalari yordamida yaratilgan, xavfsiz va ko'p tilli vazifalarni boshqarish (Todo-list) dasturidir.

![Spring Boot](https://img.shields.io/badge/Spring--Framework-6.x-brightgreen)
![Java](https://img.shields.io/badge/Java-17-blue)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blueviolet)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-Templates-orange)

---

## 🏗 Arxitektura va Xavfsizlik sxemasi
Loyiha **MVC (Model-View-Controller)** qolipiga va xavfsiz filtrlar zanjiriga asoslangan:

* **DelegatingFilterProxy & SecurityFilterChain:** Tomcat serverga kelgan so'rovlarni ushlab, Spring Security filtrlari orqali xavfsizlikni ta'minlaydi.
* **SecurityContextHolder:** Tizimga kirgan foydalanuvchining shaxsiyati (`AuthenticationPrincipal`) va uning huquqlarini (`Roles & Permissions`) `ThreadLocal` oqimida xavfsiz saqlaydi.

---

## 🚀 Asosiy imkoniyatlar
* **Autentifikatsiya (Authentication):** `CustomUserDetailsService` va `BCryptPasswordEncoder` orqali xavfsiz login/register tizimi.
* **Avtorizatsiya (Authorization):** Rollarga asoslangan ruxsatnomalar tizimi (RBAC - Role-Based Access Control).
* **Ko'p tillilik (i18n):** `LocaleResolver`, `MessageSource` va `LocaleChangeInterceptor` yordamida dinamik til o'zgartirish (ko'p tilli interfeys).
* **Ma'lumotlar bazasi (ORM):** Eski JDBC o'rniga zamonaviy `Spring Data JPA` (Hibernate) orqali relyatsion ma'lumotlar bilan ishlash.
* **CSRF Himoyasi:** `Cross-Site Request Forgery` hujumlaridan Thymeleaf orqali avtomatik generatsiya bo'luvchi xavfsizlik tokenlari yordamida himoyalanish.

---

## 🛠 Texnik stek
| Komponent | Texnologiya |
| :--- | :--- |
| **Backend Core** | Java 17, Spring MVC |
| **Data Layer** | Spring Data JPA, Hibernate, PostgreSQL |
| **Security** | Spring Security, BCrypt, CSRF Protection |
| **Internationalization** | MessageSource, LocaleResolver (i18n) |
| **Frontend UI** | Thymeleaf (`thymeleaf-extras-springsecurity6`), Bootstrap 5 |
| **Server** | Apache Tomcat 10.x |

---

## ⚙️ Loyihani sozlash va Ishga tushirish

### 1. Ma'lumotlar bazasini sozlash
PostgreSQL dasturingizda yangi `todo_db` nomli baza yarating.

### 2. Konfiguratsiya (`application.properties`)
`src/main/resources/application.properties` fayliga o'z ma'lumotlaringizni kiriting:

```properties
# Database connection
spring.datasource.url=jdbc:postgresql://localhost:5432/todo_db
spring.datasource.username=your_postgres_username
spring.datasource.password=your_postgres_password

# JPA / Hibernate settings
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# Internationalization (i18n)
spring.messages.basename=messages
spring.messages.encoding=UTF-8
