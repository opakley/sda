Sistema de Solicitações de Atendimento

Backend desenvolvido com Java e Spring Boot para gerenciamento de solicitações de atendimento com autenticação JWT, workflow multi-step, análise por cobertura regional e busca avançada utilizando Elasticsearch.

Tecnologias
Java 21
Spring Boot 3
Spring Security + JWT
PostgreSQL
Elasticsearch
Docker Compose
Swagger/OpenAPI
Spring Data JPA
ViaCEP API

Funcionalidades
Autenticação e autorização com JWT
Controle de acesso por perfis (CLIENT, ANALYST, ADMIN)
Workflow multi-step para criação de atendimentos
Persistência parcial de formulários
Fluxo de aprovação e análise
Cobertura regional por estado
Integração com ViaCEP
Busca textual com Elasticsearch
Tratamento global de exceções
Documentação com Swagger

Workflow
DRAFT
→ SUBMITTED
→ IN_REVIEW
→ APPROVED / REJECTED
Executando o projeto
Docker
docker compose up --build

Swagger
http://localhost:8080/swagger-ui/index.html

Estrutura
auth/
usuario/
atendimento/
analista/
security/
config/
exception/