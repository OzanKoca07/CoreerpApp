# CORE ERP

Monorepo:

- `coreerp/` – Spring Boot backend (REST API, JWT, vs.)
- `coreerpf/` – React + Vite frontend (ERP Admin Panel UI)

## Çalıştırma

### Backend

```bash
cd coreerp
mvn spring-boot:run   # veya kullanıyorsan: ./mvnw spring-boot:run

### Frontend
cd coreerpf
npm install
npm run dev
