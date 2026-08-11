# ACME Employee Salary Management + AI Assistant

Java 17 + Spring Boot + Angular 17 + PostgreSQL/pgvector + OpenAI-compatible RAG.

This implements the supplied assessment: an HR Manager manages salary data for 10,000 employees via web software, with backend/UI, seed data, tests, architecture/requirements/trade-off artifacts, plus an AI assistant.

## Run
1. `docker compose up -d postgres`
2. Backend: `cd backend && mvn spring-boot:run`
3. Seed: `curl -X POST "http://localhost:8080/api/seed/employees?count=10000"`
4. Frontend: `cd frontend && npm install && npm start`
5. Open http://localhost:4200

For AI set `OPENAI_API_KEY`; optional `OPENAI_BASE_URL`, `OPENAI_CHAT_MODEL`, `OPENAI_EMBEDDING_MODEL`.

Full Docker: `docker compose up --build`.

AI flow: document -> chunks -> embeddings -> pgvector -> top-K cosine retrieval -> grounded LLM answer + sources.
