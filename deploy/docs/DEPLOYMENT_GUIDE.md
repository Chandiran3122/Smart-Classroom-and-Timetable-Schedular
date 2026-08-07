# Phase 27 – Enterprise Containerization & Deployment Guide

## Overview

This guide covers containerizing, deploying, and operating the **AI-Powered Smart Classroom & Timetable Scheduler** on Kubernetes using Helm charts, with full CI/CD pipeline support.

---

## Directory Structure

```
deploy/
├── docker/
│   ├── backend/Dockerfile.prod          # Multi-stage Spring Boot JRE image
│   ├── frontend/Dockerfile.prod         # Multi-stage React + Nginx image
│   ├── ai-service/Dockerfile.prod       # Future Python AI Service image
│   ├── docker-compose.prod.yml          # Production Docker Compose stack
│   ├── docker-compose.dev.yml           # Local dev infrastructure (DB, Redis, MQ)
│   └── .env.example                     # Environment variable template
├── k8s/
│   ├── namespaces.yaml                  # prod and staging namespaces
│   ├── base/resource-limits.yaml        # ResourceQuota and LimitRange
│   ├── backend/backend-manifests.yaml   # Deployment, Service, HPA, PDB, ConfigMap, Secret
│   ├── frontend/frontend-manifests.yaml # Deployment, Service, HPA, PDB
│   ├── infrastructure/
│   │   ├── infrastructure-manifests.yaml# MySQL, Redis, RabbitMQ StatefulSets + PVCs
│   │   └── backup-cronjob.yaml          # Nightly DB backup CronJob
│   ├── networking/networking-manifests.yaml # Ingress + NetworkPolicies
│   └── monitoring/observability-stack.yaml  # Prometheus + Grafana
├── helm/smart-scheduler/
│   ├── Chart.yaml
│   ├── values.yaml                      # Default (dev) values
│   ├── values-prod.yaml                 # Production overrides
│   └── templates/
│       ├── _helpers.tpl
│       ├── backend-deployment.yaml
│       ├── backend-service.yaml
│       ├── backend-secret.yaml
│       ├── frontend-deployment.yaml
│       ├── frontend-service.yaml
│       ├── ingress.yaml
│       ├── hpa.yaml
│       └── serviceaccount.yaml
└── ci-cd/
    ├── github-actions-deploy.yml
    ├── gitlab-ci.yml
    ├── Jenkinsfile
    └── smoke-test.sh
```

---

## Section 1 – Local Development (One-Command Startup)

### Prerequisites
- Docker Desktop ≥ 4.x
- Node.js 20 LTS
- JDK 17 (Temurin)
- Maven 3.9+

### Start infrastructure services locally (DB + Redis + RabbitMQ)

```bash
cd deploy/docker
cp .env.example .env   # Edit secrets if needed
docker compose -f docker-compose.dev.yml up -d
```

### Start Backend (with hot-reload via Spring DevTools)

```bash
cd backend
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

### Start Frontend (with Vite HMR)

```bash
cd frontend
npm install
npm run dev
```

---

## Section 2 – Docker Production Build

### Build images locally

```bash
# Build backend image
docker build -f deploy/docker/backend/Dockerfile.prod \
  -t smartclassroom/backend:v1.0.0 ./backend

# Build frontend image
docker build -f deploy/docker/frontend/Dockerfile.prod \
  -t smartclassroom/frontend:v1.0.0 ./frontend
```

### Run full production stack with Docker Compose

```bash
cd deploy/docker
cp .env.example .env
docker compose -f docker-compose.prod.yml up -d
```

### Verify running services

```bash
docker compose -f docker-compose.prod.yml ps
curl http://localhost:8080/actuator/health
curl http://localhost
```

---

## Section 3 – Kubernetes Deployment (Raw Manifests)

### Prerequisites
- `kubectl` configured with cluster context
- Kubernetes 1.25+

### Apply all manifests in order

```bash
# 1. Create namespaces
kubectl apply -f deploy/k8s/namespaces.yaml

# 2. Apply resource limits
kubectl apply -f deploy/k8s/base/resource-limits.yaml

# 3. Deploy infrastructure (MySQL, Redis, RabbitMQ)
kubectl apply -f deploy/k8s/infrastructure/infrastructure-manifests.yaml

# 4. Wait for infrastructure to be ready
kubectl rollout status statefulset/mysql -n smart-scheduler-prod
kubectl rollout status statefulset/redis -n smart-scheduler-prod

# 5. Deploy application
kubectl apply -f deploy/k8s/backend/backend-manifests.yaml
kubectl apply -f deploy/k8s/frontend/frontend-manifests.yaml

# 6. Apply networking (Ingress + NetworkPolicies)
kubectl apply -f deploy/k8s/networking/networking-manifests.yaml

# 7. Deploy monitoring stack
kubectl apply -f deploy/k8s/monitoring/observability-stack.yaml

# 8. Deploy backup CronJob
kubectl apply -f deploy/k8s/infrastructure/backup-cronjob.yaml
```

### Verify deployment

```bash
kubectl get all -n smart-scheduler-prod
kubectl get pvc -n smart-scheduler-prod
kubectl get ingress -n smart-scheduler-prod
```

---

## Section 4 – Helm Chart Deployment

### Prerequisites
- Helm 3.14+

### Install (first time)

```bash
helm install smart-scheduler ./deploy/helm/smart-scheduler \
  --namespace smart-scheduler-prod \
  --create-namespace \
  --values ./deploy/helm/smart-scheduler/values-prod.yaml
```

### Upgrade (subsequent deploys)

```bash
helm upgrade smart-scheduler ./deploy/helm/smart-scheduler \
  --namespace smart-scheduler-prod \
  --values ./deploy/helm/smart-scheduler/values-prod.yaml \
  --set image.backend.tag=v1.1.0 \
  --set image.frontend.tag=v1.1.0 \
  --atomic
```

### Check release status

```bash
helm status smart-scheduler -n smart-scheduler-prod
helm history smart-scheduler -n smart-scheduler-prod
```

### Rollback to a previous revision

```bash
helm rollback smart-scheduler 1 -n smart-scheduler-prod
```

### Uninstall

```bash
helm uninstall smart-scheduler -n smart-scheduler-prod
```

---

## Section 5 – CI/CD Pipeline Setup

### GitHub Actions
1. Add the following secrets to your GitHub repository:
   - `KUBE_CONFIG` – base64-encoded `~/.kube/config`
2. On every push to `main`, the pipeline:
   - Runs all backend JUnit tests
   - Builds the React frontend
   - Builds and pushes Docker images to GHCR
   - Lints the Helm chart
   - Deploys to K8s via `helm upgrade --install`

### GitLab CI
1. Add the following CI/CD variables:
   - `KUBE_CONFIG` – base64-encoded kubeconfig
   - `CI_REGISTRY_USER`, `CI_REGISTRY_PASSWORD`

### Jenkins
1. Create credentials `registry-credentials` and `kubeconfig-prod`
2. Point a Pipeline job to the `Jenkinsfile` in `deploy/ci-cd/`

---

## Section 6 – Observability

### Access Prometheus
```bash
kubectl port-forward svc/prometheus 9090:9090 -n monitoring
```
Open: http://localhost:9090

### Access Grafana
```bash
kubectl port-forward svc/grafana 3000:3000 -n monitoring
```
Open: http://localhost:3000 (admin / GrafanaAdmin@2024!)

### Spring Boot Metrics Endpoint
- `GET /actuator/prometheus` – Prometheus-format metrics
- `GET /actuator/health` – Full health breakdown
- `GET /actuator/info` – Build and version information

---

## Section 7 – Backup & Recovery

### Manual Database Backup

```bash
# Trigger a manual backup job
kubectl create job --from=cronjob/mysql-backup manual-backup-$(date +%Y%m%d) \
  -n smart-scheduler-prod

# Check backup job status
kubectl get jobs -n smart-scheduler-prod
kubectl logs job/manual-backup-$(date +%Y%m%d) -n smart-scheduler-prod
```

### Database Restore

```bash
# Scale down backend to prevent writes
kubectl scale deployment backend --replicas=0 -n smart-scheduler-prod

# Run restore pod
kubectl run mysql-restore --rm -it \
  --image=mysql:8.0 \
  --restart=Never \
  -n smart-scheduler-prod \
  --env="MYSQL_HOST=mysql" \
  --env="MYSQL_USER=root" \
  --env="MYSQL_PASSWORD=SmartAdmin@123" \
  -- /bin/sh -c "gunzip < /backup/scheduler_db_<TIMESTAMP>.sql.gz | mysql -h mysql -u root -p scheduler_db"

# Scale backend back up
kubectl scale deployment backend --replicas=2 -n smart-scheduler-prod
```

---

## Section 8 – Troubleshooting Guide

| Problem | Command | Resolution |
|---|---|---|
| Pod stuck in `Pending` | `kubectl describe pod <name> -n smart-scheduler-prod` | Check resource quotas and PVC binding |
| Backend CrashLoopBackOff | `kubectl logs <pod> -n smart-scheduler-prod --previous` | Check DB connectivity and env vars |
| Ingress 503 | `kubectl describe ingress -n smart-scheduler-prod` | Verify service names and backend readiness |
| MySQL not starting | `kubectl logs statefulset/mysql -n smart-scheduler-prod` | Check PVC storage class availability |
| HPA not scaling | `kubectl describe hpa backend-hpa -n smart-scheduler-prod` | Ensure metrics-server is installed in cluster |
| Helm deploy stuck | `helm rollback smart-scheduler -n smart-scheduler-prod` | Force rollback and check pod events |

---

## Section 9 – Phase 28 Preparation Notes (AWS Cloud)

> **[!IMPORTANT]**
> Phase 28 will implement cloud deployment. This section describes the AWS services that will be used.

| Component | Current (Phase 27) | Phase 28 AWS Equivalent |
|---|---|---|
| Kubernetes | Local / on-prem K8s | **Amazon EKS** |
| MySQL StatefulSet | K8s StatefulSet + PVC | **Amazon RDS for MySQL** |
| Redis StatefulSet | K8s StatefulSet + PVC | **Amazon ElastiCache for Redis** |
| RabbitMQ | K8s StatefulSet | **Amazon MQ** or **SQS** |
| Container Registry | GHCR / GitLab Registry | **Amazon ECR** |
| Backup Storage | K8s PVC | **Amazon S3** |
| File/Report Storage | K8s PVC | **Amazon S3 + CloudFront** |
| Ingress | NGINX Ingress | **AWS ALB Ingress Controller** |
| TLS | cert-manager | **AWS ACM** |
| Observability | Self-hosted Prometheus/Grafana | **Amazon CloudWatch + Managed Grafana** |
| Secrets | K8s Secrets | **AWS Secrets Manager** |
| CI/CD | GitHub Actions | **GitHub Actions + AWS CodePipeline** |
