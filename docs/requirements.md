# Requirements
## Goal
Replace Excel-based salary management for ACME's HR Manager and support questions about how the organization pays employees.
## In scope
Employee directory/search/filter, salary create/update, payroll summary, 10,000 employee seed, policy-document RAG assistant with source visibility.
## Out of scope
Payroll execution, taxes, employee self-service, SSO, approvals, performance reviews and model fine-tuning.
## Reasoning
PostgreSQL fits transactional salary data. pgvector keeps the first RAG deployment simple. RAG is preferable to fine-tuning because policy documents can change without retraining.
