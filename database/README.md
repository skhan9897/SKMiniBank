# SKPublicServiceBankOfIndia - Database Setup & Migration Guide

## Overview
The banking ecosystem database is powered by **MySQL 8.0+** using `InnoDB` engine for strict ACID compliance, foreign key constraints, row-level locking (`SELECT ... FOR UPDATE`), and double-entry ledger auditing.

---

## Schema Structure

The database consists of **47 tables** categorized as:
1. **Security & Identity**: `users`, `customers`, `employees`, `roles`, `permissions`, `role_permissions`, `user_roles`, `branches`, `otp_verifications`, `login_sessions`, `registered_devices`.
2. **Account Management**: `bank_accounts`, `account_types`, `account_holders`, `account_nominees`, `account_applications`, `beneficiaries`.
3. **Double-Entry Accounting Engine**: `transactions`, `ledger_entries`, `idempotency_records`, `payment_requests`, `payment_refunds`, `payment_reversals`, `payment_reconciliation`, `transaction_limits`.
4. **Banking Products & Services**: `cards`, `card_requests`, `fixed_deposits`, `recurring_deposits`, `loans`, `loan_applications`, `loan_repayments`, `cheque_requests`.
5. **Customer Operations & Administration**: `kyc_records`, `kyc_documents`, `service_requests`, `complaints`, `notifications`, `notification_preferences`, `admin_approvals`, `audit_logs`, `fraud_alerts`, `banking_products`, `interest_rates`, `system_settings`, `provider_configurations`, `application_versions`.

---

## Database Installation & Setup Commands

### 1. Execute Master Schema
```bash
mysql -u root -p < schema.sql
```

### 2. Execute Seed Data
```bash
mysql -u root -p < seed.sql
```

---

## Developer Demo Credentials

| Role | Username | Password | Account Number | Initial Balance |
| :--- | :--- | :--- | :--- | :--- |
| **Super Admin** | `admin` | `Admin@123` | N/A | N/A |
| **Demo Customer** | `demo_customer` | `Customer@123` | `1000000001` | ₹ 50,000.00 |

---

## Foreign Key & Data Safety Policy
- **Never drop customer data**: Migrations must alter schema incrementally without destructive `DROP TABLE` operations.
- **Ledger Integrity**: Every balance update MUST have a corresponding record in `ledger_entries` tied to a `transactions` row.
