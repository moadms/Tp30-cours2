# TP 30 : Pipeline CI/CD avec Jenkins, GitHub, Docker et ngrok

> **Cours :** Architecture Microservices : Conception, Déploiement et Orchestration  
> **Auteur :** Moad Moussaoui

## Étapes d'exécution
1. **Démarrer Jenkins :** `docker compose up -d` (UI sur `http://localhost:8080`).
2. **Exposer Jenkins via Ngrok :** `ngrok http 8080` et configurer le Webhook GitHub (`<URL_NGROK>/github-webhook/`).
3. **Créer un Job Pipeline** pointant sur ce dépôt et son [`Jenkinsfile`](Jenkinsfile).
4. **Tester localement l'application :** `mvn test` puis `mvn spring-boot:run` (`GET /api/status`).
