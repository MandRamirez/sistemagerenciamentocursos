# 🎓 Sistema de Gerenciamento de Cursos

Sistema completo desenvolvido em Spring Boot para gerenciamento de cursos, professores e categorias.

## 📋 Funcionalidades

### ✅ CRUD Completo
- **Professores**: ID, Nome, Email, Imagem
- **Categorias**: ID, Nome
- **Cursos**: ID, Nome, Descrição, Data Início, Data Final, Imagem

### ✅ Relacionamentos
- Cada Professor vinculado a N cursos (1:N)
- Cada Curso tem 1 Professor (N:1)
- Cada Curso vinculado a 1 Categoria (N:1)
- Cada Categoria tem N cursos (1:N)

### ✅ Interface Pública
- Página inicial com grid de cursos
- Menu de navegação com categorias
- Sistema de busca por nome
- Filtro por categoria
- Página de detalhes completa do curso

### ✅ Área Administrativa
- Listagens em tabelas
- Ações de Editar e Excluir
- Formulários de cadastro/edição

## 🚀 Tecnologias

- Java 17
- Spring Boot 3.5.4
- Spring Data JPA
- Thymeleaf
- MySQL
- Maven
- HTML5/CSS3

## ⚙️ Como Executar

### 1. Pré-requisitos
- JDK 17+
- MySQL 8.0+
- Maven 3.6+

### 2. Configurar Banco de Dados
```sql
CREATE DATABASE spring2;
```

### 3. Configurar application.properties
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/spring2
spring.datasource.username=root
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=update
```

### 4. Executar Aplicação
```bash
mvnw spring-boot:run
```

### 5. Popular Banco (Opcional)
Execute o arquivo `dados-exemplo.sql` no MySQL para inserir dados de teste.

## 🌐 Acessar

- **Home**: http://localhost:8080/
- **Professores**: http://localhost:8080/professores
- **Categorias**: http://localhost:8080/categorias
- **Cursos**: http://localhost:8080/cursos

## 📁 Estrutura do Projeto

```
src/main/
├── java/com/web2/
│   ├── controller/       # Controllers REST
│   ├── model/           # Entidades JPA
│   ├── repository/      # Repositórios Spring Data
│   └── Web2Application.java
└── resources/
    ├── templates/       # Views Thymeleaf
    ├── static/         # CSS, JS, imagens
    └── application.properties
```

## 🎨 Screenshots

### Página Inicial
![Home](docs/home.png)

### Gerenciamento de Cursos
![Cursos](docs/cursos.png)

### Detalhes do Curso
![Detalhes](docs/detalhes.png)

## 👨‍💻 Autor

**Matías Andrés Ramírez Porto**

Desenvolvido para a disciplina de WEB2 - TADS Semestre 5

## 📄 Licença

Este projeto foi desenvolvido para fins acadêmicos.
