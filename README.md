# 📋 Spring Todo Manager

Bu loyiha **Spring MVC**, **JDBC Template** va **Spring Security** texnologiyalari yordamida yaratilgan vazifalarni boshqarish (Todo-list) tizimidir.

![Spring Boot](https://img.shields.io/badge/Spring-MVC-brightgreen)
![Java](https://img.shields.io/badge/Java-17-blue)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Data-blueviolet)

---

## 🏗 Arxitektura sxemasi
Loyiha "Separation of Concerns" (vazifalarni ajratish) tamoyiliga asoslangan.



---

## 🚀 Asosiy imkoniyatlar
* **Autentifikatsiya:** Spring Security orqali xavfsiz tizimga kirish va ro'yxatdan o'tish.
* **CRUD Operatsiyalari:** Vazifalarni qo'shish, o'qish, tahrirlash va o'chirish.
* **Xavfsizlik:** Foydalanuvchi ma'lumotlarini `BCrypt` algoritmi bilan shifrlash.
* **Ma'lumotlar bazasi:** `JdbcTemplate` orqali samarali SQL so'rovlar.

---

## 🛠 Texnik stek
| Komponent | Texnologiya |
| :--- | :--- |
| **Backend** | Java, Spring MVC |
| **Security** | Spring Security, BCrypt |
| **Database** | PostgreSQL, JDBC |
| **Frontend** | Thymeleaf, Bootstrap 5 |
| **Server** | Apache Tomcat |

---

## ⚙️ Loyihani sozlash

1. **Bazani yaratish:**
   PostgreSQL bazasida yangi `todo_db` yarating.

2. **Sozlamalar:**
   `src/main/resources/application.properties` faylida bazaga ulanish ma'lumotlarini kiritish:
   ```properties
   db.url=jdbc:postgresql://localhost:5432/todo_db
   db.user=your_username
   db.password=your_password
