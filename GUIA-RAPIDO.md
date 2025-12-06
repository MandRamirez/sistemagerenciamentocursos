# 🚀 Guia Rápido de Inicialização

## Passos para executar o projeto

### 1. Criar o banco de dados
```sql
CREATE DATABASE spring2;
```

### 2. Verificar configurações
Abra `src/main/resources/application.properties` e ajuste se necessário:
- URL do banco
- Usuário MySQL
- Senha MySQL

### 3. Executar a aplicação

**Via IDE (Eclipse/IntelliJ):**
- Botão direito em `Web2Application.java` → Run As → Java Application

**Via Terminal:**
```bash
# Windows (dentro da pasta do projeto)
mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw spring-boot:run
```

### 4. Acessar a aplicação
```
http://localhost:8080
```

### 5. Popular com dados de exemplo (Opcional)
```bash
# Execute no MySQL Workbench ou terminal MySQL
mysql -u root -p spring2 < dados-exemplo.sql
```

## 📋 Ordem de Cadastro Recomendada

1. **Categorias** primeiro → http://localhost:8080/categorias/novo
2. **Professores** depois → http://localhost:8080/professores/novo
3. **Cursos** por último → http://localhost:8080/cursos/novo

## 🔗 Links Úteis

- **Home (Pública):** http://localhost:8080/
- **Professores:** http://localhost:8080/professores
- **Categorias:** http://localhost:8080/categorias
- **Cursos:** http://localhost:8080/cursos

## ⚠️ Problemas Comuns

### Erro: "Table doesn't exist"
**Solução:** A aplicação cria as tabelas automaticamente. Apenas certifique-se que o banco `spring2` existe.

### Erro: "Access denied for user"
**Solução:** Verifique usuário e senha no `application.properties`

### Erro: "Port 8080 already in use"
**Solução:** Feche outras aplicações na porta 8080 ou adicione no `application.properties`:
```properties
server.port=8081
```

## 🎥 Demonstração para Vídeo

### Roteiro sugerido (2-3 minutos):
1. Mostrar página inicial com cursos
2. Clicar em uma categoria no menu
3. Fazer uma busca por curso
4. Entrar nos detalhes de um curso
5. Acessar área de gerenciamento (ex: Professores)
6. Cadastrar um novo item
7. Editar um item
8. Excluir um item (com confirmação)

## 💡 Dicas

- Use imagens de URL públicas (Unsplash, Pravatar, etc)
- Teste em diferentes navegadores
- Verifique a responsividade (pressione F12 → modo mobile)
- Limpe o cache se houver problemas de CSS (Ctrl+Shift+R)

## ✅ Checklist de Entrega

- [ ] Aplicação rodando sem erros
- [ ] Todos os CRUDs funcionando
- [ ] Relacionamentos funcionando
- [ ] Interface responsiva
- [ ] Busca funcionando
- [ ] Filtro por categoria funcionando
- [ ] Detalhes do curso funcionando
- [ ] Vídeo gravado e enviado

---
**Boa sorte! 🚀**
