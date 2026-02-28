# EduHub Learning Platform (Java Backend + Web UI)

This project is now a **Java Spring Boot application** with a built-in web UI, designed for local testing first and cloud deployment later.

---

## 1) Prerequisites

Install the following:

- **JDK 21+**
- **Maven 3.9+**
- **Git**

Check locally:

```bash
java -version
mvn -v
git --version
```

---

## 2) Clone and open project

```bash
git clone <your-repo-url>
cd EduHub
```

---

## 3) Run locally (backend + UI)

Start Spring Boot:

```bash
mvn spring-boot:run
```

Open in browser:

- UI: `http://localhost:8080`
- Company API: `http://localhost:8080/api/company`
- Courses API: `http://localhost:8080/api/courses`

---

## 4) API quick checks (curl)

### Get company profile

```bash
curl http://localhost:8080/api/company
```

### Get courses

```bash
curl http://localhost:8080/api/courses
```

### Create inquiry

```bash
curl -X POST http://localhost:8080/api/inquiries \
  -H "Content-Type: application/json" \
  -d '{
    "studentName":"Aarav",
    "classSegment":"Std 10-12",
    "course":"PCMB",
    "email":"aarav@example.com"
  }'
```

### Create payment order (stub endpoint)

```bash
curl -X POST http://localhost:8080/api/payments/create-order \
  -H "Content-Type: application/json" \
  -d '{
    "courseId":"pcmb-integrated",
    "amountInr":34000,
    "provider":"razorpay"
  }'
```

---

## 5) Run tests

```bash
mvn test
```

If your environment blocks Maven Central (HTTP 403), run this on a network that allows dependency download, or configure your enterprise Maven mirror in `~/.m2/settings.xml`.

---

## 6) Project structure

```text
src/main/java/com/eduhub/app
  ├── EduHubApplication.java
  ├── controller/
  ├── model/
  └── service/
src/main/resources/static
  ├── index.html
  ├── script.js
  └── styles.css
src/test/java/com/eduhub/app/controller
```

---

## 7) Payment gateway integration plan (next)

Use `POST /api/payments/create-order` as integration point:

1. Add provider SDK/service client (Razorpay/Stripe/PayU).
2. Move API keys to environment variables/secrets.
3. Persist order + status in DB.
4. Add webhook endpoint for payment confirmation.
5. Reconcile payment + enrollment in one transaction boundary.

---

## 8) Cloud deployment guidelines (GCP / AWS / Azure)

### Minimum for 1,000 concurrent users

- Single Spring Boot service behind load balancer
- Managed PostgreSQL + Redis
- CDN for static assets
- Basic autoscaling and monitoring

### Scale path to 1–2 lakh concurrent users

- Split services (catalog, enrollment, payment, reporting)
- Kubernetes (GKE / EKS / AKS) with HPA
- Queue/event-driven processing for heavy workflows
- Read replicas + cache strategy
- Centralized logs, metrics, tracing, and alerting

---

## 9) Common troubleshooting

- **Port already in use:** run on another port
  ```bash
  mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
  ```
- **Maven download errors (403/timeout):** set up mirror/proxy in Maven settings.
- **UI loads but no course data:** ensure backend is running and `/api/company`, `/api/courses` return 200.

---

If you want, next I can add:

- Dockerfile + docker-compose
- production-ready `application.yml`
- real Razorpay/Stripe integration skeleton
- JWT login + student/admin roles
