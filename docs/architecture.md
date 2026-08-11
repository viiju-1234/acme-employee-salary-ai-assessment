# Architecture
Angular 17 -> Spring Boot REST -> PostgreSQL/pgvector. Salary operations use JPA transactions. AI documents are chunked; embeddings are stored in pgvector; questions retrieve top-K chunks using cosine distance and send only retrieved context to an LLM. AI credentials stay server-side.
