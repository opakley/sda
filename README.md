Workflow de atendimento

O fluxo do atendimento foi dividido em múltiplas etapas para simular preenchimento progressivo de informações.

Step 1
tipo de serviço
título
descrição
Step 2
CEP
número
complemento
integração automática com ViaCEP
Step 3
prioridade
valor estimado
data preferencial
aceite dos termos
Fluxo de status
DRAFT
→ SUBMITTED
→ IN_REVIEW
→ APPROVED / REJECTED
Regras de negócio implementadas
persistência parcial do formulário
controle de ownership
apenas o dono pode editar seu atendimento
apenas analistas autorizados podem analisar
cobertura regional por estado
validação de transições de status
validações customizadas
proteção de endpoints por perfil
Elasticsearch

Os atendimentos são indexados automaticamente no Elasticsearch para permitir busca textual avançada.

Exemplo:

GET /analista/atendimentos/buscar?termo=internet
Docker

O projeto pode ser executado completamente via Docker Compose.

Subir ambiente completo
docker compose up --build

Serviços disponíveis:

Serviço	Porta
API	8080
PostgreSQL	5432
Elasticsearch	9200
Swagger

Documentação da API disponível em:

http://localhost:8080/swagger-ui/index.html
Fluxo básico de uso
Registrar usuário
POST /auth/register

Exemplo:

{
"nome": "Analista Jose",
"email": "analista@email.com",
"senha": "123456",
"role": "ANALYST"
}
Login
POST /auth/login
{
"email": "analista@email.com",
"senha": "123456"
}
Criar atendimento
POST /atendimentos
Preencher etapas
PUT /atendimentos/{id}/step1
PUT /atendimentos/{id}/step2
PUT /atendimentos/{id}/step3
Enviar atendimento
POST /atendimentos/{id}/submit
Fluxo do analista
POST /analista/atendimentos/{id}/iniciar
POST /analista/atendimentos/{id}/decidir
Funcionalidades implementadas
JWT Authentication
Role-based authorization
Workflow multi-step
Elasticsearch
Integração ViaCEP
Docker Compose
Swagger/OpenAPI
Global Exception Handler
Cobertura regional por analista
Busca textual avançada
Persistência parcial
Regras de negócio
Estrutura do Projeto
src/main/java/com/kleyson/solicitacao

├── auth
├── usuario
├── atendimento
├── analista
├── security
├── config
├── exception


## Exemplos de uso 

### Registrar usuário

```bash
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Cliente",
    "email": "cliente@email.com",
    "senha": "123456",
    "role": "CLIENT"
  }'
Login
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "cliente@email.com",
    "senha": "123456"
  }'
Criar atendimento
curl -X POST http://localhost:8080/atendimentos \
  -H "Authorization: Bearer SEU_TOKEN"
Step 1
curl -X PUT http://localhost:8080/atendimentos/ID_DO_ATENDIMENTO/step1 \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer SEU_TOKEN" \
  -d '{
    "tipoServico": "INSTALLATION",
    "titulo": "Instalação de internet",
    "descricao": "Preciso instalar internet na minha residência com urgência."
  }'
Step 2
curl -X PUT http://localhost:8080/atendimentos/ID_DO_ATENDIMENTO/step2 \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer SEU_TOKEN" \
  -d '{
    "cep": "01001000",
    "numero": "123",
    "complemento": "Casa"
  }'
Step 3
curl -X PUT http://localhost:8080/atendimentos/ID_DO_ATENDIMENTO/step3 \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer SEU_TOKEN" \
  -d '{
    "prioridade": "HIGH",
    "dataPreferencial": "2026-05-20",
    "valorEstimado": 150.00,
    "termosAceitos": true
  }'
Enviar atendimento
curl -X POST http://localhost:8080/atendimentos/ID_DO_ATENDIMENTO/submit \
  -H "Authorization: Bearer SEU_TOKEN"
Configurar cobertura do analista
curl -X POST http://localhost:8080/admin/analistas/coberturas \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer TOKEN_ADMIN" \
  -d '{
    "analistaId": "ID_DO_ANALISTA",
    "estados": ["SP", "RJ"]
  }'
Buscar atendimentos com Elasticsearch
curl -X GET "http://localhost:8080/analista/atendimentos/buscar?termo=internet" \
  -H "Authorization: Bearer TOKEN_ANALYST"
Decidir atendimento
curl -X POST http://localhost:8080/analista/atendimentos/ID_DO_ATENDIMENTO/decidir \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer TOKEN_ANALYST" \
  -d '{
    "decisao": "APPROVE",
    "comentario": "Solicitação aprovada com sucesso."
  }'