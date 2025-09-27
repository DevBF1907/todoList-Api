# 📝 Todo List - Spring Boot



## 🏗️ Estrutura do Projeto

```bash
todo-list/
│
├── src/main/java/brenno/todoList/
│   ├── controller/
│   │   └── TaskController.java
│   ├── model/
│   │   └── Task.java
│   ├── repository/
│   │   └── TaskRepository.java
│   ├── service/
│   │   └── TaskService.java
│   └── TodoListApplication.java
│
├── src/main/resources/
│   └── application.properties
│
└── pom.xml
```
---

## 🛠️ Tecnologias Utilizadas
Backend
Java 17

Spring Boot 3.x

Spring Data JPA

Spring Web

Banco de Dados
MySQL 8.0+

Ferramentas
Maven - Gerenciamento de dependências

Hibernate - ORM

--- 

## 📋 Funcionalidades Atuais

✅ Implementadas
CRUD completo de tarefas

API RESTful

Banco MySQL integrado

Filtro por status (concluído/pendente)

Timestamps automáticos

---
# 📡 Endpoints da API

## 🔄 **Operações de Tarefas**

| Método | Endpoint | Descrição | Parâmetros | Status de Sucesso | Status de Erro |
|--------|----------|-----------|------------|------------------|----------------|
| **GET** | `/tasks` | Lista todas as tarefas | - | 200 OK | 500 Internal Server Error |
| **POST** | `/tasks` | Cria uma nova tarefa | `title` (string), `description` (string) | 201 Created | 400 Bad Request |
| **GET** | `/tasks/{id}` | Busca tarefa por ID | `id` (path variable) | 200 OK | 404 Not Found |
| **PUT** | `/tasks/{id}` | Atualiza tarefa existente | `id` (path variable), `title`, `description`, `completed` | 200 OK | 404 Not Found |
| **DELETE** | `/tasks/{id}` | Exclui uma tarefa | `id` (path variable) | 200 OK | 404 Not Found |
| **GET** | `/tasks/status/{completed}` | Filtra tarefas por status | `completed` (path variable - true/false) | 200 OK | 400 Bad Request |


---

# 📊 Evolução e Próximos Passos

## Fase 1: MVP ✅ CONCLUÍDA

✅ CRUD completo de tarefas

✅ Integração com MySQL

✅ API RESTful funcional

✅ Operações básicas (CREATE, READ, UPDATE, DELETE)

✅ Filtros por status

## Fase 2: Melhorias 🔄 EM ANDAMENTO

🔄 Sistema de validações de dados

🔄 Tratamento global de erros

🔄 Paginação de resultados

🔄 Testes unitários e de integração

🔄 Logs e monitoramento básico

## Fase 3: Funcionalidades Avançadas ⏳ PRÓXIMOS

⏳ Sistema de autenticação e autorização

⏳ Documentação automática (Swagger/OpenAPI)

⏳ Interface web (Frontend)

⏳ Cache para melhor performance

⏳ Upload de arquivos/anexos

## Fase 4: Preparação para Produção ⏳ FUTURO

⏳ Configuração de ambiente de produção

⏳ Deploy e containerização (Docker)

⏳ Monitoramento e métricas

⏳ CI/CD pipeline

⏳ Backup e recuperação de dados

## 🎯 Status Atual do Projeto
✅ FUNCIONALIDADES IMPLEMENTADAS:

API REST completa

Integração com banco MySQL

Operações CRUD

Filtros básicos

Estrutura MVC organizada

# 🔜 PRÓXIMAS ENTREGAS:

Validações de campos obrigatórios

Tratamento personalizado de erros

Paginação nas listagens

Testes automatizados
