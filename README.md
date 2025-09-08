# API de Tarefas - Trabalho da Faculdade

**Aluno:** Matheus - RU: 4822103  
**Projeto:** API REST para gerenciamento de tarefas

## 📋 Checklist do Professor (Rubrica)

- [x] CRUD completo (POST/GET/PUT/DELETE)
- [x] Spring Boot + Spring Web + Spring Data JPA + MySQL Driver
- [x] Entidade **Tarefa**: `id`, `nome`, `dataEntrega`, `responsavel`
- [ ] Prints do Postman dos **4 testes** (com **nome + RU** no registro)
- [ ] Link do repositório (GitHub) funcional

## 🚀 Como Executar

### Pré-requisitos
- JDK 17 ou superior
- MySQL em execução
- Maven 3.6+

### Configuração do Banco
```sql
CREATE DATABASE tasksdb CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
CREATE USER 'tasksuser'@'localhost' IDENTIFIED BY 'taskspass';
GRANT ALL PRIVILEGES ON tasksdb.* TO 'tasksuser'@'localhost';
FLUSH PRIVILEGES;
```

### Executar a Aplicação
```bash
cd tasks-api
mvn spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

## 📊 Endpoints da API

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST   | `/tarefas` | Criar nova tarefa |
| GET    | `/tarefas` | Listar todas as tarefas |
| GET    | `/tarefas/{id}` | Buscar tarefa por ID |
| PUT    | `/tarefas/{id}` | Atualizar tarefa |
| DELETE | `/tarefas/{id}` | Deletar tarefa |

## 🧪 Testes com Postman

### 1. Inserir Tarefa (POST)
```json
{
  "nome": "Desenvolvimento da API",
  "responsavel": "Matheus 4822103",
  "dataEntrega": "2025-12-12"
}
```

### 2. Listar Tarefas (GET)
```
GET http://localhost:8080/tarefas
```

### 3. Atualizar Tarefa (PUT)
```json
{
  "nome": "Desenvolvimento da API - Atualizada",
  "responsavel": "Matheus 4822103",
  "dataEntrega": "2025-12-15"
}
```

### 4. Deletar Tarefa (DELETE)
```
DELETE http://localhost:8080/tarefas/1
```

## 🏗️ Estrutura do Projeto

```
src/
├── main/java/com/maugus/tasks/
│   ├── TasksApiApplication.java      # Classe principal
│   ├── controller/
│   │   └── TarefaController.java     # Controlador REST
│   ├── model/
│   │   └── Tarefa.java               # Entidade JPA
│   └── repository/
│       └── TarefaRepository.java     # Interface Repository
└── main/resources/
    └── application.properties        # Configurações
```

## 🛠️ Tecnologias Utilizadas

- **Spring Boot 3.2.0**
- **Spring Web** - Para criar APIs REST
- **Spring Data JPA** - Para persistência de dados
- **MySQL** - Banco de dados relacional
- **Bean Validation** - Para validação de dados
- **Maven** - Gerenciamento de dependências

## 📝 Modelo de Dados

### Entidade Tarefa
```java
{
  "id": Long,
  "nome": String (obrigatório),
  "dataEntrega": LocalDate (formato: YYYY-MM-DD),
  "responsavel": String (obrigatório)
}
```