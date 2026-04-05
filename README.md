# FinanceMe Banking Microservice

DevOps Certification Project — StarAgile | Banking & Finance Domain

---

## Tech Stack
- Java 11 + Spring Boot 2.7
- Spring Data JPA + H2 (local) / MySQL RDS (AWS)
- Maven, Docker, Jenkins CI/CD
- TestNG + JUnit 5

---

## Run Locally (H2 in-memory)

```bash
git clone https://github.com/<your-username>/financeme.git
cd financeme
mvn spring-boot:run
```

App starts at: http://localhost:8080
H2 Console: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:financedb`)

---

## Run Tests + Generate HTML Report

```bash
mvn test
# Report: target/surefire-reports/index.html
```

---

## Run on AWS (MySQL RDS)

```bash
export RDS_ENDPOINT=your-rds-endpoint.rds.amazonaws.com
export RDS_DB_NAME=financeme
export RDS_USERNAME=admin
export RDS_PASSWORD=yourpassword

mvn spring-boot:run -Dspring.profiles.active=aws
```

---

## Docker

```bash
# Build
docker build -t financeme:latest .

# Run locally
docker run -p 8080:8080 \
  -e RDS_ENDPOINT=your-rds-endpoint \
  -e RDS_DB_NAME=financeme \
  -e RDS_USERNAME=admin \
  -e RDS_PASSWORD=yourpassword \
  financeme:latest
```

---

## API Endpoints

### POST /createAccount
```bash
curl -X POST http://localhost:8080/createAccount \
  -H "Content-Type: application/json" \
  -d '{
    "holderName": "John Doe",
    "accountType": "SAVINGS",
    "balance": 50000.00,
    "policyType": "STANDARD",
    "email": "john.doe@financeme.com",
    "phone": "9876543210",
    "isActive": true
  }'
```

### PUT /updateAccount/{accountNo}
```bash
curl -X PUT http://localhost:8080/updateAccount/1 \
  -H "Content-Type: application/json" \
  -d '{
    "holderName": "John Doe Updated",
    "accountType": "CURRENT",
    "balance": 75000.00,
    "policyType": "PREMIUM",
    "phone": "9876543210",
    "isActive": true
  }'
```

### GET /viewPolicy/{accountNo}
```bash
curl http://localhost:8080/viewPolicy/1
```

### DELETE /deletePolicy/{accountNo}
```bash
curl -X DELETE http://localhost:8080/deletePolicy/1
```

### GET /health
```bash
curl http://localhost:8080/health
```

---

## Preloaded Accounts

| Account No | Name | Type | Policy | Balance |
|---|---|---|---|---|
| 1 | Rajesh Kumar | SAVINGS | STANDARD | ₹75,000 |
| 2 | Priya Sharma | CURRENT | PREMIUM | ₹2,50,000 |
| 3 | Arjun Mehta | INVESTMENT | CORPORATE | ₹5,00,000 |
| 4 | Sunita Patel | SAVINGS | STANDARD | ₹42,000 |
| 5 | Vikram Nair | CURRENT | PREMIUM | ₹1,80,000 |

---

## Reference Solution
https://github.com/StarAgileDevOpsTraining/star-agile-banking-finance.git