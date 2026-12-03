# SKPublicServiceBankOfIndia - Production Banking Ecosystem

## Overview
**SKPublicServiceBankOfIndia** is an independent digital banking ecosystem consisting of:
1. **Shared Java REST API Backend**: Java 17 LTS, Apache Tomcat 9 (`javax.servlet`), JDBC HikariCP, BCrypt security, Gson serialization.
2. **Double-Entry Accounting Ledger Engine**: Atomic transactions, row locking (`SELECT ... FOR UPDATE`), balance checks, idempotency, and full transaction state tracking (`INITIATED` -> `PENDING` -> `SUCCESS`/`FAILED`).
3. **MySQL 8 Database**: 47 normalized tables with constraints, indexes, seeds, and migrations.
4. **Responsive Banking Website**: JSP, JSTL, Bootstrap 5, ES6 Fetch API client, featuring Public Portal, Customer Dashboard, and Admin Control Panel with Maker-Checker approval workflow.
5. **Native Android Application**: Native Java, Retrofit 2, ViewBinding, SessionManager, Material Components in Indian Tricolour theme.

---

## Directory Modules
```text
SKPublicServiceBankOfIndia/
├── backend/ & src/main/java/com/skpublicservicebankofindia/  # REST API & Ledger Engine
├── web/ & src/main/webapp/                                   # JSP Front-End & Admin Portal
├── android/                                                  # Native Android Java Application
├── database/                                                 # MySQL Schema, Seeds & Readme
├── deployment/                                               # Dockerfile & Docker Compose
└── README.md
```

---

## Database Credentials & Default Accounts

| Account Role | Username | Password | Account Number | Initial Balance |
| :--- | :--- | :--- | :--- | :--- |
| **Super Admin** | `admin` | `Admin@123` | N/A | N/A |
| **Demo Customer** | `demo_customer` | `Customer@123` | `1000000001` | ₹ 50,000.00 |

---

## How to Build & Run locally

### 1. Database Setup
Import `database/schema.sql` and `database/seed.sql` into MySQL 8.0+:
```bash
mysql -u root -p < database/schema.sql
mysql -u root -p < database/seed.sql
```

### 2. Maven Backend Build
Build the WAR package using Java 17:
```bash
mvn clean package
```

### 3. Docker One-Touch Launch
```bash
cd deployment
docker-compose up --build
```
Access Web Application at: `http://localhost:8080/SKPublicServiceBankOfIndia/`

---

## Android Application Setup
1. Open `android/` directory in Android Studio.
2. Sync Gradle files (`build.gradle`).
3. Build & Run on Emulator or Physical Device (`compileSdk 34`, `minSdk 24`).

---

## API Endpoints Reference

- **POST** `/api/auth/login`: Authenticates user & issues JWT token
- **POST** `/api/auth/register`: Customer account onboarding
- **GET** `/api/accounts/list`: Retrieves customer accounts & balance
- **POST** `/api/transactions/transfer`: Atomic double-entry money transfer
- **GET** `/api/cards/list`: Retrieves virtual RuPay debit cards
- **GET** `/api/admin/dashboard-stats`: Returns system-wide financial statistics
