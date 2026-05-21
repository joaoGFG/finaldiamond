# 📚 Book Club Diamond

A modern application to manage a book club with **Artificial Intelligence** integration for intelligent reading recommendations.

> **Project built with Spring Boot 4.0.6, Vaadin 25.1.5 and Spring AI 2.0.0-M6**

---

## 🎯 Overview

**Book Club Diamond** is a complete platform that allows you to:

- ✅ Manage a book collection
- ✅ Schedule and track club meetings
- ✅ Generate personalized AI recommendations
- ✅ Interactive chat with literary assistant
- ✅ Modern and responsive web interface with Vaadin

---

## 🚀 Main Features

### 📖 Book Management
- Add new books to the collection
- Search books by title
- Filter by genre
- View details (title, author, genre, summary)

### 🤝 Club Meetings
- Schedule new meetings
- Define discussion topic
- Specify meeting location
- View upcoming meetings

### 🤖 AI-Powered Recommendations
- Generate personalized recommendations based on:
  - **Genre**: Science Fiction, Mystery, Romance, Fantasy, Non-Fiction, Poetry
  - **Mood/Intention**: Relaxing, Stimulating, Melancholic, Adventurous, Contemplative
- View recommendation history
- Reading intensity indicator (0-100)

### 💬 Literary Assistant Chat
- Real-time interactive conversation
- Specialist in literature
- Context memory in conversations

---

## 🛠️ Tech Stack

### Backend
| Technology | Version | Purpose |
|------------|---------|---------|
| **Spring Boot** | 4.0.6 | Web framework |
| **Spring Data JPA** | Latest | ORM and persistence |
| **Spring AI** | 2.0.0-M6 | LLM integration (OpenAI) |
| **Lombok** | Latest | Boilerplate reduction |
| **H2 Database** | Latest | In-memory database |

### Frontend
| Technology | Version | Purpose |
|------------|---------|---------|
| **Vaadin** | 25.1.5 | Reactive web framework |
| **TypeScript** | Latest | Type-safe frontend |
| **LitElement** | Latest | Web components |

### Others
- **Java** 21
- **Maven** 3.8+
- **OpenAI API** for AI (ChatGPT)

---

## 📦 Project Structure

```
projectdiamond/
├── src/main/java/br/com/fiap/projectdiamond/
│   ├── ProjectdiamondApplication.java      # Main class
│   └── bookclub/
│       ├── config/
│       │   └── AiConfig.java               # AI configuration
│       ├── controller/                     # (REST endpoints - future)
│       ├── dto/
│       │   └── BookRecommendation.java     # Recommendation DTO
│       ├── model/
│       │   ├── Book.java                   # Entity - Book
│       │   ├── ClubMeeting.java            # Entity - Meeting
│       │   └── RecommendationLog.java      # Entity - Recommendation Log
│       ├── repository/
│       │   ├── BookRepository.java         # Repository - Books
│       │   ├── ClubMeetingRepository.java  # Repository - Meetings
│       │   └── RecommendationLogRepository.java # Repository - Logs
│       ├── service/
│       │   ├── BookService.java            # Business Logic - Books
│       │   ├── ClubMeetingService.java     # Business Logic - Meetings
│       │   ├── RecommendationService.java  # Business Logic - AI Recommendations
│       │   └── ChatService.java            # Business Logic - Chat
│       ├── tools/                          # Tools for AI
│       └── view/
│           ├── ChatView.java               # View - Chat
│           └── (BookClubMainView.java)     # View - Main (in development)
├── src/main/resources/
│   ├── application.properties               # Configuration
│   ├── static/                             # Static files
│   └── templates/                          # Templates (if any)
├── pom.xml                                 # Maven configuration
├── mvnw / mvnw.cmd                         # Maven Wrapper
└── README.md                               # This file
```

---

## ⚙️ Setup and Installation

### Prerequisites
- Java 21 or higher
- Maven 3.8+
- Valid OpenAI API key account
- Git (optional)

### Step-by-Step Installation

#### 1. Clone the repository
```bash
git clone https://github.com/joaoGFG/finaldiamond.git
cd projectdiamond
```

#### 2. Configure OpenAI API Key
Create a `.env` file at the project root or set the environment variable:

```bash
# Windows (PowerShell)
$env:OPENAI_API_KEY="sk-your-key-here"

# Linux/macOS
export OPENAI_API_KEY="sk-your-key-here"
```

Or edit `src/main/resources/application.properties`:
```properties
spring.ai.openai.api-key=sk-your-key-here
```

#### 3. Compile and run
```bash
# Using Maven Wrapper (recommended)
./mvnw spring-boot:run

# Or with Maven installed
mvn spring-boot:run
```

#### 4. Access the application
Open your browser at: **http://localhost:8080**

---

## 🔧 AI Configuration

### application.properties

```properties
# OpenAI Configuration
spring.ai.openai.api-key=${OPENAI_API_KEY:sk-your-api-key-here}
spring.ai.openai.base-url=https://api.openai.com/v1

# Chat Client Configuration
spring.ai.openai.chat.model=gpt-4-turbo-preview
spring.ai.openai.chat.temperature=0.7

# Embedding Configuration
spring.ai.openai.embedding.model=text-embedding-3-small
```

### Available Models
- **Chat**: `gpt-4-turbo-preview`, `gpt-4`, `gpt-3.5-turbo`
- **Embedding**: `text-embedding-3-small`, `text-embedding-3-large`

---

## 🎨 Componentes Principais

### Models (Entidades)

#### Book.java
```java
- id: Long (PK)
- title: String
- author: String
- genre: String
- summary: String (até 3000 caracteres)
```

#### ClubMeeting.java
```java
- id: Long (PK)
- topic: String
- location: String
- meetingDate: LocalDateTime
```

#### RecommendationLog.java
```java
- id: Long (PK)
- requestedGenre: String
- recommendedBook: String
- reason: String (até 3000 caracteres)
- intensity: Integer (0-100)
```

### Services

#### BookService
```java
findAll(Pageable)           // Listar com paginação
findById(id)                // Buscar por ID
findByGenre(genre)          // Buscar por gênero
searchByTitle(title)        // Buscar por título
create(...)                 // Criar novo livro
update(id, ...)            // Atualizar livro
delete(id)                  // Deletar livro
```

#### ClubMeetingService
```java
findAll(Pageable)           // Listar com paginação
findById(id)                // Buscar por ID
findUpcoming()              // Próximas reuniões
create(...)                 // Criar reunião
update(id, ...)            // Atualizar reunião
delete(id)                  // Deletar reunião
```

#### RecommendationService
```java
generateAndSaveRecommendation(genre, mood)  // Gerar recomendação com IA
getAllRecommendationLogs()                  // Listar recomendações
getRecommendationLogById(id)               // Buscar recomendação
deleteRecommendationLog(id)                 // Deletar recomendação
```

#### ChatService
```java
sendMessage(message)        // Enviar mensagem para IA
// Com memória de contexto e histórico
```

---

## 📱 Views (Interface)

### ChatView
- Rota: `/`
- Componentes:
  - `MessageList`: Exibe histórico de mensagens
  - `MessageInput`: Campo de entrada para o usuário
- Funcionalidades:
  - Conversa interativa com IA
  - Tratamento de erros
  - Histórico de mensagens

### BookClubMainView (Futuro)
- Rota: `/main`
- Abas:
  - 📖 **Livros**: CRUD completo + busca
  - 🤝 **Reuniões**: Agendamento + listagem
  - ✨ **Recomendações IA**: Geração + histórico

---

## 🗄️ Banco de Dados

### Banco H2 (Em Memória)
- URL: `jdbc:h2:mem:projectdiamond`
- Usuário: `sa`
- Senha: (vazia)
- Console H2: http://localhost:8080/h2

### Configuração JPA
```properties
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
```

---

## 🔌 API Endpoints (Futuro)

```
GET    /api/books              - Listar livros
GET    /api/books/:id          - Obter livro
POST   /api/books              - Criar livro
PUT    /api/books/:id          - Atualizar livro
DELETE /api/books/:id          - Deletar livro

GET    /api/meetings           - Listar reuniões
POST   /api/meetings           - Criar reunião
DELETE /api/meetings/:id       - Cancelar reunião

GET    /api/recommendations    - Listar recomendações
POST   /api/recommendations    - Gerar nova recomendação
DELETE /api/recommendations/:id - Deletar recomendação

POST   /api/chat               - Enviar mensagem
```

---

## 🧪 Testes

Executar testes:
```bash
mvn test
```

Testes com cobertura:
```bash
mvn test jacoco:report
```

---

## 🐛 Troubleshooting

### Erro: "API key not configured"
**Solução**: Verifique se a variável `OPENAI_API_KEY` está configurada corretamente.

### Erro: "H2 Console not available"
**Solução**: Verifique se `spring.h2.console.enabled=true` no `application.properties`.

### Erro: "Port 8080 already in use"
**Solução**: Altere a porta em `application.properties`:
```properties
server.port=8081
```

### Erro ao compilar com Java inferior a 21
**Solução**: Atualize o Java para versão 21 ou superior.

---

## 📝 Variáveis de Ambiente

| Variável | Descrição | Exemplo |
|----------|-----------|---------|
| `OPENAI_API_KEY` | Chave de API do OpenAI | `sk-...` |
| `SPRING_PROFILES_ACTIVE` | Perfil ativo | `dev`, `prod` |
| `SERVER_PORT` | Porta do servidor | `8080` |
| `LOGGING_LEVEL_ROOT` | Nível de log | `INFO`, `DEBUG` |

---

## 📚 Referências e Documentação

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Spring AI](https://spring.io/projects/spring-ai)
- [Vaadin Documentation](https://vaadin.com/docs)
- [OpenAI API Reference](https://platform.openai.com/docs/api-reference)
- [H2 Database](http://www.h2database.com/)

---

## 🤝 Contribuindo

1. Faça um fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

---

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo `LICENSE` para mais detalhes.

---

## 👨‍💻 Autor

**João Gabriel** - [@joaoGFG](https://github.com/joaoGFG)

Desenvolvido como projeto educacional na **FIAP**.

---

## 🎓 Competências Demonstradas

- ✅ Spring Boot e Spring Framework
- ✅ Spring Data JPA e Hibernate
- ✅ Spring AI e integração com LLMs
- ✅ Vaadin para interfaces web
- ✅ Arquitetura em camadas (MVC/Service Layer)
- ✅ RESTful API design
- ✅ Banco de dados relacionais (H2)
- ✅ Maven e gerenciamento de dependências
- ✅ Git e controle de versão

---

## 📊 Roadmap Futuro

- [ ] Autenticação e autorização com Spring Security
- [ ] Endpoints REST API completos
- [ ] Testes unitários e integração
- [ ] Docker e containerização
- [ ] CI/CD com GitHub Actions
- [ ] Interface mobile
- [ ] Análise de recomendações (analytics)
- [ ] Integração com redes sociais
- [ ] Exportação de relatórios (PDF)

---

## 🆘 Suporte

Para dúvidas ou reportar bugs, abra uma [Issue](https://github.com/joaoGFG/finaldiamond/issues) no repositório.

---

**Última atualização**: Maio 2026
**Status**: Em desenvolvimento 🚀
