Digital Banking System

A microservices-based digital banking backend built with Java and Spring Boot. Instead of keeping everything in one big app, it splits banking tasks—like managing accounts, sending money, checking for fraud, sending alerts, and handling Razorpay payments—into separate services that talk to each other in real time. To keep data safe and consistent, it uses the SAGA pattern to handle failed steps cleanly and triggers OTP verification whenever a transaction looks risky.

Tech Stack

Backend: Java, Spring Boot

Messaging & Cache: Apache Kafka (with ZooKeeper), Redis

Database: MySQL 8.0

Payments & Security: Razorpay integration, real-time fraud checks, OTP verification

Containerization: Docker & Docker Compose

Core Services

Account Service (account-service): Handles user accounts and balances using MySQL for storage and Redis for fast lookups.

Transaction Service: Processes money transfers and coordinates multi-step transactions across services using Kafka and the SAGA pattern.

Fraud & Security Service: Checks transactions in real time and asks for an OTP if anything unusual is detected.

Notifications & Payments: Sends transaction updates to users and connects with Razorpay for external payments.

Local Infrastructure

The docker-compose.yml setup runs the supporting services locally on a shared Docker network (banking-network):

MySQL (3306): Main relational database with persistent volume storage

Redis (6379): Caching layer for low-latency reads

Apache Kafka (9092) & ZooKeeper: Event streaming between microservices

Getting Started

Prerequisites

Java 17+

Maven

Docker & Docker Compose

A Razorpay developer account (for API keys)

1. Start the Infrastructure

Spin up MySQL, Redis, Kafka, and ZooKeeper using Docker Compose:

docker-compose up -d


2. Configure Environment Variables

Update the application.yml or .env files in your services with your local database credentials and Razorpay API keys:

RAZORPAY_KEY_ID=your_key_id
RAZORPAY_KEY_SECRET=your_key_secret


3. Run the Microservices

Start each Spring Boot microservice individually:

cd account-service
./mvnw spring-boot:run


(Repeat for the Transaction, Fraud, Notification, and Payment services.)

How a Transaction Works

Initiation: A user starts a transfer or Razorpay payment via the Transaction Service.

Fraud Check: The Fraud Service evaluates the request in real time. If flagged as suspicious, an OTP verification workflow is triggered.

SAGA Execution: Kafka events coordinate balance updates across services. If any step fails, compensating actions roll back the changes so balances stay accurate.

Notification: Once completed, the Notification Service alerts the user.
