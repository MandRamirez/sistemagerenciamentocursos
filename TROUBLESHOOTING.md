# 🔧 Guia de Solução de Problemas (Troubleshooting)

## 🚨 Problemas Comuns e Soluções

### 1. Erro: "Failed to configure a DataSource"

**Problema:** A aplicação não consegue conectar ao MySQL.

**Soluções:**
```
✅ Verifique se o MySQL está rodando
✅ Confirme que o banco 'spring2' existe: CREATE DATABASE spring2;
✅ Verifique usuário e senha no application.properties
✅ Teste a conexão manualmente no MySQL Workbench
```

**Como verificar:**
```bash
# Windows - Verificar se MySQL está rodando
services.msc
# Procure por "MySQL" e verifique se está "Em execução"

# Ou via comando
mysql -u root -p
```

---

### 2. Erro: "Table 'spring2.professores' doesn't exist"

**Problema:** As tabelas não foram criadas automaticamente.

**Soluções:**
```
✅ Confirme: spring.jpa.hibernate.ddl-auto=update no application.properties
✅ Delete o banco e recrie: DROP DATABASE spring2; CREATE DATABASE spring2;
✅ Reinicie a aplicação
✅ Verifique logs de erro no console
```

---

### 3. Erro: "Port 8080 already in use"

**Problema:** Outra aplicação está usando a porta 8080.

**Solução 1 - Mudar a porta:**
```properties
# Adicione no application.properties
server.port=8081
```

**Solução 2 - Fechar a aplicação na porta 8080:**
```bash
# Windows
netstat -ano | findstr :8080
taskkill /PID [PID_NUMBER] /F

# Substitua [PID_NUMBER] pelo número encontrado
```

---

### 4. Imagens não aparecem nos cards

**Problema:** URLs de imagens inválidas ou bloqueadas.

**Soluções:**
```
✅ Teste a URL no navegador primeiro
✅ Use HTTPS (não HTTP)
✅ Use URLs de sites confiáveis (Unsplash, Pravatar)
✅ Verifique se a URL está completa
✅ Deixe em branco para usar imagem padrão
```

**URLs testadas que funcionam:**
```
https://i.pravatar.cc/150?img=12
https://images.unsplash.com/photo-1517694712202-14dd9538aa97?w=500
```

---

### 5. CSS não está sendo aplicado

**Problema:** Página aparece sem estilização.

**Soluções:**
```
✅ Confirme que style.css está em: src/main/resources/static/
✅ Limpe o cache do navegador: Ctrl + Shift + R (Windows/Linux) ou Cmd + Shift + R (Mac)
✅ Verifique se há erros no console do navegador (F12)
✅ Confirme o link no HTML: <link rel="stylesheet" th:href="@{/style.css}">
✅ Reinicie a aplicação Spring Boot
```

---

### 6. Erro ao excluir categoria/professor

**Problema:** "Cannot delete or update a parent row: a foreign key constraint fails"

**Causa:** Existem cursos vinculados à categoria ou professor.

**Solução:**
```
✅ Primeiro exclua os cursos relacionados
✅ Ou edite os cursos para mudar categoria/professor
✅ Depois exclua a categoria/professor
```

---

### 7. Validação não está funcionando

**Problema:** Formulários aceitam dados inválidos.

**Soluções:**
```
✅ Confirme @Valid no controller: public String salvar(@Valid @ModelAttribute ...)
✅ Verifique se as anotações estão nos Models (@NotBlank, @Email, etc)
✅ Verifique se há th:errors no HTML
✅ Reinicie a aplicação
```

---

### 8. Data não está sendo salva corretamente

**Problema:** Erro ao salvar datas ou formato errado.

**Soluções:**
```
✅ Use formato yyyy-MM-dd no input HTML
✅ Confirme @DateTimeFormat(pattern = "yyyy-MM-dd") no Model
✅ Use LocalDate (não Date)
✅ Verifique timezone do MySQL
```

---

### 9. Relacionamentos não funcionam

**Problema:** Cursos não aparecem vinculados a professor/categoria.

**Soluções:**
```
✅ Confirme @ManyToOne e @OneToMany corretos
✅ Verifique @JoinColumn(name = "...")
✅ Confirme que IDs foram salvos corretamente
✅ Use th:field="*{professor.id}" no select do formulário
✅ Verifique se professor/categoria existem antes de criar curso
```

---

### 10. Busca não funciona

**Problema:** Busca não retorna resultados.

**Soluções:**
```
✅ Confirme o método no Repository: findByNomeContainingIgnoreCase
✅ Verifique se o parâmetro está sendo passado: @RequestParam String termo
✅ Teste com nomes parciais (ex: "Java" deve encontrar "Java Completo")
✅ Verifique se há cursos cadastrados
```

---

### 11. Layout quebrado no mobile

**Problema:** Site não se adapta em telas pequenas.

**Soluções:**
```
✅ Confirme meta viewport no HTML: <meta name="viewport" content="width=device-width, initial-scale=1.0">
✅ Verifique media queries no CSS
✅ Teste com F12 → Toggle Device Toolbar
✅ Use display: flex e grid com wrapping
```

---

### 12. Erro 404 ao acessar páginas

**Problema:** Página não encontrada.

**Verificações:**
```
✅ Confirme o @GetMapping no Controller
✅ Verifique o nome do template HTML (deve corresponder ao return)
✅ Templates devem estar em: src/main/resources/templates/
✅ Use th:href="@{/cursos}" (não /cursos.html)
```

---

### 13. Caracteres especiais (ç, ã, é) aparecem estranhos

**Problema:** Encoding errado.

**Soluções:**
```
✅ Adicione no application.properties:
spring.datasource.url=jdbc:mysql://localhost:3306/spring2?useUnicode=true&characterEncoding=UTF-8

✅ Confirme charset no HTML: <meta charset="UTF-8">

✅ Configure MySQL:
ALTER DATABASE spring2 CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

---

### 14. Aplicação demora muito para iniciar

**Problema:** Startup lento.

**Possíveis causas e soluções:**
```
✅ Desative DevTools se não estiver usando
✅ Reduza logging: logging.level.root=WARN no application.properties
✅ Verifique conexão com banco (pode estar tentando reconectar)
✅ Feche outros programas pesados
```

---

### 15. Formulário não envia dados

**Problema:** Ao clicar em Salvar, nada acontece.

**Verificações:**
```
✅ Confirme method="post" no <form>
✅ Verifique th:action="@{/cursos/salvar}"
✅ Confirme th:object="${curso}" no form
✅ Use th:field="*{nome}" nos inputs
✅ Verifique se há erros no console do navegador (F12)
✅ Confirme que o botão está dentro do form
```

---

## 🔍 Como Debugar

### 1. Verificar Logs da Aplicação
```
Procure no console por:
- "Error"
- "Exception"
- "Failed"
- Linhas em vermelho
```

### 2. Console do Navegador
```
Pressione F12 → Console
Procure por erros JavaScript ou de carregamento
```

### 3. Verificar Banco de Dados
```sql
-- Verificar se tabelas existem
SHOW TABLES;

-- Ver estrutura de uma tabela
DESCRIBE cursos;

-- Verificar dados
SELECT * FROM cursos;
SELECT * FROM professores;
SELECT * FROM categorias;
```

---

## 📞 Checklist Rápido de Diagnóstico

Antes de pedir ajuda, verifique:

- [ ] MySQL está rodando?
- [ ] Banco 'spring2' existe?
- [ ] application.properties está correto?
- [ ] Aplicação iniciou sem erros?
- [ ] Há dados cadastrados?
- [ ] URLs estão corretas?
- [ ] Cache do navegador foi limpo?
- [ ] Console tem erros?
- [ ] Testou em outro navegador?

---

## 💡 Dicas Gerais

1. **Sempre leia os logs** - Eles indicam o problema
2. **Teste uma coisa de cada vez** - Não mude tudo de uma vez
3. **Use F12** - Console do navegador é seu amigo
4. **Reinicie quando necessário** - Aplicação e navegador
5. **Verifique o básico primeiro** - Banco, conexão, porta

---

## 🆘 Ainda com Problemas?

Se nada funcionar:

1. Verifique se seguiu o GUIA-RAPIDO.md
2. Revise o README.md
3. Compare seu código com os exemplos
4. Verifique se todas as dependências estão no pom.xml
5. Tente criar um projeto novo e copiar os arquivos

---

**Lembre-se:** A maioria dos problemas é de configuração básica! 🔧
