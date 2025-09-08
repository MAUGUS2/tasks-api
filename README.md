# Tasks API - Sistema de Gerenciamento de Tarefas

## 📋 Sobre o Projeto

API REST desenvolvida com Spring Boot para gerenciamento de tarefas, implementando operações CRUD completas. Projeto desenvolvido para a disciplina de Desenvolvimento Web - Back End.

**Aluno:** Matheus Augusto  
**Matrícula:** 4822103  

## 🚀 Tecnologias Utilizadas

- **Java 17+**
- **Spring Boot 3.5.5**
- **Spring Data JPA**
- **MySQL 8.0**
- **Maven 3.9+**
- **Jakarta Validation**

## 📦 Estrutura do Projeto

```
tasks.api/
├── src/
│   ├── main/
│   │   ├── java/com/maugus/tasks/api/
│   │   │   ├── controller/     # Controllers REST
│   │   │   ├── model/          # Entidades JPA
│   │   │   ├── repository/     # Interfaces Repository
│   │   │   └── Application.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── pom.xml
```

## 🔧 Configuração do Ambiente

### Pré-requisitos

- Java 17 ou superior
- Maven 3.9 ou superior
- MySQL 8.0 ou superior

### Configuração do Banco de Dados

1. Criar o banco de dados:
```sql
CREATE DATABASE tasksdb;
```

2. Criar usuário e conceder permissões:
```sql
CREATE USER 'tasksuser'@'localhost' IDENTIFIED BY 'taskspass';
GRANT ALL PRIVILEGES ON tasksdb.* TO 'tasksuser'@'localhost';
FLUSH PRIVILEGES;
```

### Configuração da Aplicação

O arquivo `application.properties` já está configurado:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/tasksdb
spring.datasource.username=tasksuser
spring.datasource.password=taskspass
spring.jpa.hibernate.ddl-auto=update
```

## 🏃‍♂️ Como Executar

1. Clone o repositório:
```bash
git clone [URL_DO_REPOSITORIO]
cd tasks.api
```

2. Compile o projeto:
```bash
mvn clean compile
```

3. Execute a aplicação:
```bash
mvn spring-boot:run
```

A API estará disponível em: `http://localhost:8080`

## 📌 Endpoints da API

### Listar todas as tarefas
```http
GET /tasks
```

### Buscar tarefa por ID
```http
GET /tasks/{id}
```

### Criar nova tarefa
```http
POST /tasks
Content-Type: application/json

{
  "nome": "Nome da tarefa",
  "dataEntrega": "2025-12-31",
  "responsavel": "Nome do responsável"
}
```

### Atualizar tarefa
```http
PUT /tasks/{id}
Content-Type: application/json

{
  "nome": "Nome atualizado",
  "dataEntrega": "2025-12-31",
  "responsavel": "Responsável atualizado"
}
```

### Deletar tarefa
```http
DELETE /tasks/{id}
```

## 🧪 Testando a API

### Com cURL

Criar tarefa:
```bash
curl -X POST http://localhost:8080/tasks \
  -H "Content-Type: application/json" \
  -d '{"nome":"Nova Tarefa","dataEntrega":"2025-12-31","responsavel":"Matheus"}'
```

Listar tarefas:
```bash
curl http://localhost:8080/tasks
```

Atualizar tarefa:
```bash
curl -X PUT http://localhost:8080/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{"nome":"Tarefa Atualizada","dataEntrega":"2025-12-31","responsavel":"Matheus"}'
```

Deletar tarefa:
```bash
curl -X DELETE http://localhost:8080/tasks/1
```

## 📊 Modelo de Dados

### Entidade Tarefa

| Campo | Tipo | Descrição | Validações |
|-------|------|-----------|------------|
| id | Long | ID único (auto-incremento) | - |
| nome | String | Nome da tarefa | @NotBlank |
| dataEntrega | LocalDate | Data de entrega | - |
| responsavel | String | Responsável pela tarefa | @NotBlank |

## 🔍 Códigos de Status HTTP

- `200 OK` - Requisição bem-sucedida
- `201 Created` - Recurso criado com sucesso
- `204 No Content` - Recurso deletado com sucesso
- `404 Not Found` - Recurso não encontrado
- `400 Bad Request` - Dados inválidos

## 🛠️ Comandos Úteis

```bash
# Executar testes
mvn test

# Gerar JAR
mvn clean package

# Executar JAR
java -jar target/tasks.api-0.0.1-SNAPSHOT.jar

# Limpar projeto
mvn clean
```

## 📝 Observações

- A aplicação cria automaticamente as tabelas no banco de dados na primeira execução
- O Hibernate está configurado com `ddl-auto=update` para atualizar o schema automaticamente
- Spring DevTools está habilitado para hot reload durante desenvolvimento

## 👨‍💻 Autor

**Matheus Augusto**  
Desenvolvimento Web - Back End  
2025

---

*Projeto desenvolvido como trabalho acadêmico*