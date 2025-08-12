# High-Performance Digital Currency Financial Trading System  

## Project Overview

This project is a high-performance digital currency financial trading system built on Java Microservices architecture, designed to address scalability, performance, and maintenance limitations in legacy monolithic trading systems.

## Project Structure

This project consists of **3 sub-projects**:  
- `financial-trading-backend`: Backend microservices (Java/Spring Cloud) for core trading logic, order matching, and user management.  
- `trading-system-manager`: Vue-based admin frontend for system configuration, user roles, and risk control.  
- `trading-system-website`: Vue-based public frontend for traders (order placement, market data, K-line charts).  


## Tech Stack  
| Layer       | Tech Stack                          |  
|-------------|-------------------------------------|  
| Backend     | Spring Boot, Spring Cloud Alibaba   |  
| Messaging   | RocketMQ (asynchronous ops)         |  
| Databases   | MySQL (structured), MongoDB (logs)  |  
| Caching     | Redis Cluster (1M+ QPS)             |  
| Frontends   | Vue.js (both UIs)                   |  
| Deployment  | Docker, Kubernetes (auto-scaling)   |  


## Quick Start  

### 1. Clone & Navigate  
```bash  
git clone https://github.com/TaaKey/financial-trading-system  
cd financial-trading-system  
```

### 2. Install & Run Frontends (Vue)  
For `trading-system-manager` and `trading-system-website`:  
```bash  
# Go to frontend dir (e.g., trading-system-website)  
cd trading-system-website  
npm install && npm run dev  

# Repeat for trading-system-manager  
cd ../trading-system-manager  
npm install && npm run dev  
```

### 3. Build & Deploy Backend (Java)  
```bash  
cd financial-trading-backend  
mvn clean package -Dmaven.test.skip=true  

# Deploy with Docker/K8s (optional)  
docker-compose up -d  
# Or kubectl apply -f k8s/deployment.yaml  
```


## Access Interfaces  
- **Public Site**: `http://localhost:8080` (trading, market data).  
- **Admin Portal**: `http://localhost:8081` (system config, user management).  
- **API Docs**: `http://localhost:[gateway-port]/swagger-ui.html`  
