# 🎓 Sistema de Gerenciamento de Cursos

Sistema completo desenvolvido em Spring Boot para gerenciamento de cursos, professores e categorias.

## 📋 Funcionalidades

### Etapa 1 ✅
- CRUD completo de Professores (ID, Nome, Email, Imagem)
- CRUD completo de Categorias (ID, Nome)
- Listagem em tabelas com ações de Editar e Excluir

### Etapa 2 ✅
- CRUD completo de Cursos (ID, Nome, Descrição, Data Início, Data Final, Imagem)
- Relações entre entidades:
  - Cada Professor está vinculado a N cursos
  - Cada Curso tem 1 professor
  - Cada Curso está vinculado a 1 Categoria
  - Cada Categoria tem N cursos

### Etapa 3 - FINAL ✅
- Interface moderna e responsiva
- Página inicial com:
  - Menu/navegação com categorias cadastradas
  - Sistema de busca por nome de curso
  - Grid de cursos com informações básicas e imagem
- Filtro de cursos por categoria
- Página de detalhes completa de cada curso
- Listagens administrativas em formato de tabela

## 🚀 Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3.5.4**
- **Spring Data JPA**
- **Thymeleaf** (Template Engine)
- **MySQL** (Banco de dados)
- **Maven** (Gerenciador de dependências)
- **HTML5/CSS3** (Interface moderna e responsiva)

## 📦 Estrutura do Projeto

```
web2/
├── src/
│   └── main/
│       ├── java/com/web2/
│       │   ├── controller/
│       │   │   ├── HomeController.java
│       │   │   ├── ProfessorController.java
│       │   │   ├── CategoriaController.java
│       │   │   └── CursoController.java
│       │   ├── model/
│       │   │   ├── Professor.java
│       │   │   ├── Categoria.java
│       │   │   └── Curso.java
│       │   ├── repository/
│       │   │   ├── ProfessorRepository.java
│       │   │   ├── CategoriaRepository.java
│       │   │   └── CursoRepository.java
│       │   └── Web2Application.java
│       └── resources/
│           ├── static/
│           │   └── style.css
│           ├── templates/
│           │   ├── home.html
│           │   ├── curso-detalhes.html
│           │   ├── professor/
│           │   │   ├── listar.html
│           │   │   └── form.html
│           │   ├── categoria/
│           │   │   ├── listar.html
│           │   │   └── form.html
│           │   └── curso/
│           │       ├── listar.html
│           │       └── form.html
│           └── application.properties
└── dados-exemplo.sql
```

## ⚙️ Configuração e Instalação

### 1. Pré-requisitos
- JDK 17 ou superior
- MySQL 8.0 ou superior
- Maven 3.6+
- IDE (Eclipse, IntelliJ IDEA, VS Code)

### 2. Configuração do Banco de Dados

Crie o banco de dados no MySQL:
```sql
CREATE DATABASE spring2;
```

### 3. Configuração da Aplicação

O arquivo `application.properties` já está configurado:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/spring2
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
```

**Importante:** Ajuste a senha do MySQL se necessário.

### 4. Executar a Aplicação

#### Opção 1: Via IDE
1. Importe o projeto como Maven Project
2. Execute a classe `Web2Application.java`

#### Opção 2: Via Terminal
```bash
cd C:\Users\mandr\OneDrive\Documents\TADS\semestre5\WEB2\web2
mvnw spring-boot:run
```

### 5. Popular o Banco de Dados (Opcional)

Execute o arquivo `dados-exemplo.sql` no MySQL para inserir dados de teste:
```bash
mysql -u root -p spring2 < dados-exemplo.sql
```

## 🌐 Acessando a Aplicação

Após iniciar, acesse:
- **Home (Pública):** http://localhost:8080/
- **Gerenciar Professores:** http://localhost:8080/professores
- **Gerenciar Categorias:** http://localhost:8080/categorias
- **Gerenciar Cursos:** http://localhost:8080/cursos

## 📱 Funcionalidades da Interface

### Página Inicial (Home)
- ✅ Menu com todas as categorias cadastradas
- ✅ Campo de busca para pesquisar cursos por nome
- ✅ Grid responsivo com cards de cursos
- ✅ Informações exibidas: Nome, Categoria, Professor, Datas, Imagem
- ✅ Botão para ver detalhes completos do curso

### Filtro por Categoria
- ✅ Ao clicar em uma categoria, mostra apenas cursos daquela categoria
- ✅ Indicação visual da categoria selecionada

### Busca de Cursos
- ✅ Busca por nome (case-insensitive)
- ✅ Mostra resultados encontrados
- ✅ Mensagem quando não há resultados

### Detalhes do Curso
- ✅ Página dedicada com todas as informações do curso
- ✅ Imagem destacada
- ✅ Descrição completa
- ✅ Informações do professor (nome e email)
- ✅ Categoria
- ✅ Datas de início e fim
- ✅ Botões para voltar e ver mais cursos da categoria

### Área Administrativa
- ✅ Tabelas com todas as informações
- ✅ Botões de Editar e Excluir
- ✅ Formulários de cadastro/edição
- ✅ Validação de campos
- ✅ Confirmação antes de excluir

## 🎨 Design

- Interface moderna com gradiente roxo/azul
- Cards com hover effects e animações
- Design totalmente responsivo
- Ícones para melhor UX
- Cores consistentes e agradáveis
- Formulários bem estruturados
- Tabelas com alternância de cores

## 🔧 Recursos Técnicos

### Backend
- Relacionamentos JPA (OneToMany, ManyToOne)
- Validações com Bean Validation
- Repository Pattern
- Controllers RESTful
- Auto-criação de tabelas com Hibernate

### Frontend
- Templates Thymeleaf
- CSS3 com Flexbox e Grid
- Media Queries para responsividade
- Animações CSS
- Formulários com validação client-side

## 📝 Modelo de Dados

### Professor
- `id` (Long, PK, Auto-increment)
- `nome` (String, NotBlank)
- `email` (String, NotBlank, Email)
- `imagem` (String, URL)
- Relacionamento: OneToMany com Curso

### Categoria
- `id` (Long, PK, Auto-increment)
- `nome` (String, NotBlank)
- Relacionamento: OneToMany com Curso

### Curso
- `id` (Long, PK, Auto-increment)
- `nome` (String, NotBlank)
- `descricao` (String, NotBlank, TEXT)
- `dataInicio` (LocalDate, NotNull)
- `dataFinal` (LocalDate, NotNull)
- `imagem` (String, URL)
- `professor_id` (Long, FK, NotNull)
- `categoria_id` (Long, FK, NotNull)
- Relacionamentos: ManyToOne com Professor e Categoria

## 🎯 Como Usar

### Cadastrar Dados
1. Primeiro, cadastre **Categorias** (ex: Programação, Design)
2. Depois, cadastre **Professores** (nome, email, imagem)
3. Por fim, cadastre **Cursos** vinculando professor e categoria

### Visualizar na Home
1. Acesse http://localhost:8080/
2. Veja todos os cursos em cards
3. Clique nas categorias para filtrar
4. Use a busca para encontrar cursos específicos
5. Clique em "Ver Detalhes" para ver informações completas

### Gerenciar
- Use os botões no menu admin (topo) para acessar as áreas de gerenciamento
- Edite ou exclua registros conforme necessário

## ✨ Diferenciais do Projeto

- ✅ Interface profissional e moderna
- ✅ Código limpo e bem organizado
- ✅ Validações completas
- ✅ Relacionamentos bem implementados
- ✅ Responsivo para todos os dispositivos
- ✅ UX intuitiva
- ✅ Design consistente
- ✅ Fácil manutenção e extensão

## 📹 Vídeo Demonstrativo

Para criar o vídeo demonstrativo:
1. Inicie a aplicação
2. Mostre a página inicial com os cursos
3. Demonstre a navegação pelas categorias
4. Faça uma busca
5. Entre nos detalhes de um curso
6. Mostre as áreas administrativas (CRUD)
7. Cadastre/edite/exclua um registro de cada tipo

## 🐛 Solução de Problemas

### Erro de conexão com banco
- Verifique se o MySQL está rodando
- Confirme o nome do banco (spring2)
- Verifique usuário e senha no application.properties

### Tabelas não são criadas
- Confirme que `spring.jpa.hibernate.ddl-auto=update` está configurado
- Reinicie a aplicação

### Imagens não aparecem
- Use URLs válidas e acessíveis
- Exemplo: https://i.pravatar.cc/150 para avatares

## 👨‍💻 Autor

Desenvolvido para a disciplina de WEB2 - TADS Semestre 5

---

**Prazo Final:** 30/09 às 23h59
**Status:** ✅ Completo - Todas as 3 etapas implementadas
#   s i s t e m a g e r e n c i a m e n t o c u r s o s  
 