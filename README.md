# URL Shortener - Distributed Backend System

A scalable distributed URL Shortener backend built using:

- Java 21
- Spring Boot
- PostgreSQL
- Redis
- Apache Kafka
- Docker
- Nginx Load Balancer

This project simulates a production-style distributed backend architecture with:
- multiple backend instances
- distributed caching
- asynchronous analytics processing
- load balancing
- event-driven architecture

---

# 🚀 Features

## URL Shortening
- Convert long URLs into short URLs
- Base62 encoded short codes
- Snowflake-based distributed ID generation

---

## URL Redirection
- Redirect short URL → original long URL
- High-speed retrieval using Redis caching

---

## Analytics Tracking
Tracks:
- total clicks
- unique visitors
- timestamp
- IP address

---

## Kafka Event Streaming
Analytics processing is asynchronous using Kafka.

Instead of:

Request → Save Analytics → Respond

the system does:

Request → Publish Kafka Event → Immediate Response
                          ↓
                   Consumer saves analytics

This improves scalability and response time.

---

## Redis Caching
Redis is used to:
- cache short URL lookups
- reduce PostgreSQL load
- improve redirect performance

---

## Horizontal Scaling
The system runs multiple backend instances:

- app1
- app2
- app3

All sharing:
- PostgreSQL
- Redis
- Kafka

---

## Nginx Load Balancer
Nginx distributes traffic across backend instances using round-robin load balancing.

Architecture:

                NGINX
             localhost:80
                   |
      -------------------------
      |           |           |
    app1        app2        app3

---

# 🏗️ Architecture

                Client
                   |
                   v
             NGINX Load Balancer
                   |
      --------------------------------
      |              |              |
      v              v              v
    App1           App2           App3
      |              |              |
      --------------------------------
                   |
          -------------------
          |        |        |
          v        v        v
      PostgreSQL  Redis   Kafka
                               |
                               v
                     Analytics Consumer

---

# ⚙️ Tech Stack

| Technology | Purpose |
|---|---|
| Spring Boot | Backend framework |
| PostgreSQL | Persistent storage |
| Redis | Caching |
| Kafka | Event streaming |
| Docker | Containerization |
| Docker Compose | Multi-container orchestration |
| Nginx | Load balancing |
| Snowflake ID | Distributed unique ID generation |

---

# 🚀 Running the Project

## 1. Clone Repository

```bash
git clone <your-repo-url>
cd UrlShortener
```

## 2. Build Spring Boot Application

```bash
mvn clean package -DskipTests
```

## 3. Build Docker Image

```bash
docker build -t url-shortener .
```

## 4. Start All Services

```bash
docker-compose up -d --build
```

---

# 🚀 Services

| Service | Port |
|---|---|
| Nginx | 80 |
| PostgreSQL | 5432 |
| Redis | 6379 |
| Kafka | 9092 |
| Zookeeper | 2181 |

---

# 👨‍💻 Author

Kiran Namburi

Built as a backend engineering and distributed systems learning project.
