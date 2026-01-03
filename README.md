# Jenkins Infrastructure (Industry Standard)

This repository contains a **production-grade Jenkins setup** using:

- Docker Compose
- Jenkins Configuration as Code (JCasC)
- Job DSL
- Multibranch Pipelines
- Externalized secrets

---

## Architecture

GitHub → Jenkins → Docker Hub → Render

Jenkins is **fully reproducible**.  
No manual UI configuration is required.

---

## Directory Structure

infra/
├── docker-compose.yml
├── jenkins.yaml
├── secrets.env
├── jobs/
│   └── backend-gateway.groovy
└── README.md

---

## Prerequisites

- Docker
- Docker Compose
- GitHub Personal Access Token (classic)

---

## Setup Instructions

1. Clone this repository

2. Edit `secrets.env`
   - Add GitHub PAT
   - Add Docker Hub credentials
   - Add Render deploy webhook

3. Start Jenkins

   docker compose up -d

4. Open Jenkins

   http://localhost:8080

5. Login
   - Username: admin
   - Password: from `secrets.env`

---

## Adding New Jobs

1. Create a new file in `jobs/`
   Example:
   jobs/auth-service.groovy

2. Restart Jenkins OR reload JCasC

   docker compose restart jenkins

---

## Important Rules

- ❌ Do NOT create jobs manually in UI
- ❌ Do NOT store secrets in Git
- ✅ All changes via code
- ✅ Jenkins can be destroyed & recreated safely

---

## This setup gives you

- Stateless Jenkins
- Version-controlled configuration
- Easy scaling to many projects
- Clean multibranch pipelines
- Enterprise-grade DevOps workflow
