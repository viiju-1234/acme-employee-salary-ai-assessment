# Performance
Employee APIs are paginated. Search columns are indexed. RAG sends only top-K chunks to the model. Embeddings are generated once and reused. For production monitor p95 API/database/LLM latency, token usage, retrieval scores, errors and connection-pool saturation.
