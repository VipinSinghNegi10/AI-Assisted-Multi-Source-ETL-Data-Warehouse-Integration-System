# 🚀 AI-Assisted Multi-Source ETL Data Warehouse Integration System

## 📌 Project Overview

The AI-Assisted Multi-Source ETL Data Warehouse Integration System is an enterprise-style data engineering project developed using Java, MySQL, MongoDB, and GLM-4 AI.

The platform integrates data from multiple heterogeneous sources, performs automated data cleaning and transformation, loads data into a centralized Data Warehouse, stores semi-structured data in MongoDB, generates business analytics, validates data quality, and leverages Artificial Intelligence to recommend data-cleaning rules.

This project simulates a real-world data integration platform used by organizations to consolidate customer, transaction, and activity data for reporting and decision-making.

---

## 🎯 Objectives

- Integrate data from multiple sources
- Perform ETL (Extract, Transform, Load)
- Build a Star Schema Data Warehouse
- Implement Incremental Data Loading
- Generate Business Intelligence Analytics
- Store Semi-Structured Data in MongoDB
- Validate Data Quality
- Log ETL Executions and Errors
- Apply AI-Assisted Data Understanding
- Generate AI-Based Data Cleaning Recommendations

---

## 🏗️ System Architecture

```text
                users.csv
                     │
                     ▼
          AI Data Understanding
                     │
                     ▼
              Data Cleaning
                     │
                     ▼
         Data Quality Validation
                     │
                     ▼
     ┌──────────────────────────┐
     │       MySQL Warehouse    │
     └──────────────────────────┘
                     │
                     ▼
               Analytics

logs.json ───────► MongoDB

reviews.json ────► MongoDB

source_orders ───► Star Schema
```

---

## 🔄 ETL Workflow

### Extract

Data is extracted from:

- CSV Files
- MySQL Database
- JSON Files

Sources:

- users.csv
- logs.json
- reviews.json
- source_orders

### Transform

- Missing Value Handling
- Email Validation
- Phone Validation
- Duplicate Removal
- Date Standardization
- Data Normalization

### Load

#### MySQL

- users_cleaned
- dim_user
- dim_item
- dim_date
- fact_order

#### MongoDB

- user_logs
- product_reviews

---

## 🤖 AI-Assisted Data Understanding

The project integrates GLM-4 AI (BigModel) to analyze raw datasets before transformation.

### AI Capabilities

- Automatic Field Interpretation
- Missing Value Detection
- Invalid Format Detection
- Duplicate Record Identification
- Date Inconsistency Detection
- Cleaning Rule Recommendation

### Example Output

```text
Field: email
Issue: Missing values detected

Suggested Rule:
Replace missing values with UNKNOWN
```

---

## 🎯 AI Accuracy Evaluation

The system evaluates AI-generated recommendations and calculates an accuracy score.

```text
===== AI VALIDATION REPORT =====

Detected Issues:
- Email quality issues
- Phone validation issues
- Duplicate records
- Date format issues

AI Accuracy: 100.00%
Assessment: HIGH
```

---

## 🧠 AI Recommendation Persistence

AI recommendations are stored in MySQL.

Table:

```text
ai_recommendations
```

Columns:

- id
- recommendation
- accuracy_score
- created_at

Benefits:

- AI Audit Trail
- Historical Analysis
- Recommendation Tracking

---

## 🏢 Data Warehouse Design

### Star Schema

```text
               dim_user
                    |
                    |
dim_date ---- fact_order ---- dim_item
```

### Dimension Tables

- dim_user
- dim_item
- dim_date

### Fact Table

- fact_order

---

## 🔄 Incremental ETL

Instead of reprocessing all data:

```sql
SELECT *
FROM source_orders;
```

The system loads only new records:

```sql
SELECT *
FROM source_orders
WHERE updated_at > last_sync_time;
```

---

## 📊 Data Quality Reporting

Generated Metrics:

- Total Records
- Unique Users
- Missing Emails
- Invalid Emails
- Invalid Phones
- Missing Rate
- Invalid Rate
- Salary Statistics

---

## 🍃 MongoDB Integration

### User Activity Logs

Collection:

- user_logs

### Product Reviews

Collection:

- product_reviews

---

## 📈 Analytics

### MySQL Analytics

- Monthly GMV
- Product Sales Ranking
- Category Revenue Analysis
- Customer Spending Analysis

### MongoDB Analytics

- Average Product Rating
- Negative Review Detection
- Aggregation Pipeline Analysis

---

## ✅ Data Consistency Validation

Validated Pipelines:

### CSV → MySQL

users.csv → users_cleaned

### JSON → MongoDB

logs.json → user_logs

### MySQL → Warehouse

source_orders → fact_order

---

## ⚠️ ETL Error Logging

Table:

- etl_error_log

Stores:

- Pipeline Name
- Source Count
- Target Count
- Error Message
- Timestamp

---

## 📜 ETL Execution Logging

Table:

- etl_log

Tracks:

- Start Time
- End Time
- Rows Processed
- Success Count
- Failure Count
- Execution Duration

---

## 🗄️ Database Tables

| Table | Purpose |
|---------|----------|
| users_cleaned | Cleaned CSV data |
| source_orders | Raw order data |
| dim_user | User dimension |
| dim_item | Product dimension |
| dim_date | Date dimension |
| fact_order | Sales fact table |
| etl_log | Execution logs |
| etl_error_log | Error logs |
| etl_sync_tracker | Incremental ETL tracking |
| ai_recommendations | AI recommendation storage |

---

## 🛠️ Technology Stack

### Backend

- Java 8
- JDBC
- Maven

### Databases

- MySQL
- MongoDB

### Libraries

- Jackson Databind
- Apache Commons CSV
- MongoDB Java Driver
- MySQL Connector/J

### AI

- GLM-4 (BigModel AI)

---

## 🚀 Installation

### Clone Repository

```bash
git clone https://github.com/your-username/etl-project.git
```

### Build Project

```bash
mvn clean install
```

### Run Application

```bash
mvn exec:java
```

Or run:

```text
EtlProjectApplication.java
```

---

## 🎓 Learning Outcomes

- ETL Pipeline Development
- Data Engineering Concepts
- Data Warehouse Modeling
- Star Schema Design
- MongoDB Document Modeling
- Incremental Data Processing
- Data Quality Validation
- Business Intelligence Analytics
- AI-Assisted Data Understanding
- AI Recommendation Evaluation
- Enterprise ETL Monitoring

---

## 🔮 Future Enhancements

- Spring Boot Migration
- REST APIs
- Docker Deployment
- Apache Kafka Integration
- Apache Airflow Scheduling
- Real-Time Streaming ETL
- Cloud Deployment

---

## 👨‍💻 Author

**VIPIN SINGH NEGI**

Developed as an AI-Assisted Multi-Source ETL Data Warehouse Integration System using Java, MySQL, MongoDB, and GLM-4 AI.
