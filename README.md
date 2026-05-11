# Bài tập 1 - Khởi tạo Hệ thống Quản lý Bệnh viện

## Phần 1 - Phân tích

`spring-boot-starter-web` được gọi là một Starter vì nó là một dependency tổng hợp do Spring Boot cung cấp. Khi khai báo Starter này, Gradle sẽ tự kéo về nhóm thư viện cần thiết để xây dựng ứng dụng web MVC thay vì phải khai báo từng thư viện nhỏ lẻ.

Các thư viện thường được kéo theo gồm:

- Spring MVC để xây dựng controller, request mapping, REST API.
- Embedded Tomcat để chạy ứng dụng trực tiếp mà không cần cài Tomcat riêng.
- Jackson để chuyển đổi JSON.
- Spring Boot auto-configuration cho web application.
- Các thư viện logging mặc định của Spring Boot.

## Phần 2 - Thực thi

Project dùng Gradle Groovy, Spring Web và Lombok. Khi chạy ứng dụng, class `HospitalWebApplication` in log:

```text
Hospital Web Service is ready on Embedded Tomcat!
```
