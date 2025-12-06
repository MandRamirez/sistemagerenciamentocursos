# ✅ Checklist de Teste do Sistema

## 🔧 Configuração Inicial

- [ ] MySQL instalado e rodando
- [ ] Banco `spring2` criado
- [ ] Aplicação Spring Boot iniciada sem erros
- [ ] Console sem erros de conexão

## 📚 CRUD de Categorias

- [ ] Acessar http://localhost:8080/categorias
- [ ] Clicar em "➕ Nova Categoria"
- [ ] Cadastrar categoria (ex: "Programação")
- [ ] Verificar se aparece na lista
- [ ] Clicar em "✏️ Editar"
- [ ] Alterar o nome
- [ ] Salvar e verificar alteração
- [ ] Tentar excluir uma categoria sem cursos
- [ ] Verificar mensagem de confirmação

### Categorias Sugeridas para Teste:
- Programação
- Design
- Marketing
- Negócios

## 👨‍🏫 CRUD de Professores

- [ ] Acessar http://localhost:8080/professores
- [ ] Clicar em "➕ Novo Professor"
- [ ] Preencher nome (ex: "Carlos Silva")
- [ ] Preencher email (ex: "carlos@email.com")
- [ ] Adicionar URL de imagem (opcional)
- [ ] Salvar e verificar na lista
- [ ] Verificar se imagem aparece
- [ ] Editar professor
- [ ] Alterar dados
- [ ] Salvar e verificar alteração
- [ ] Excluir professor sem cursos vinculados

### Professores Sugeridos para Teste:
- Carlos Silva (carlos@email.com)
- Ana Santos (ana@email.com)
- João Oliveira (joao@email.com)

## 📖 CRUD de Cursos

- [ ] Acessar http://localhost:8080/cursos
- [ ] Clicar em "➕ Novo Curso"
- [ ] Preencher nome (ex: "Java Completo")
- [ ] Preencher descrição (mínimo 50 caracteres)
- [ ] Selecionar categoria
- [ ] Selecionar professor
- [ ] Definir data de início
- [ ] Definir data final (após início)
- [ ] Adicionar URL de imagem (opcional)
- [ ] Salvar e verificar na lista
- [ ] Verificar todos os campos na tabela
- [ ] Editar curso
- [ ] Alterar professor e categoria
- [ ] Salvar e verificar alteração
- [ ] Excluir curso

### Cursos Sugeridos para Teste:
1. Java Completo (Programação, Professor 1)
2. UI/UX Design (Design, Professor 2)
3. Marketing Digital (Marketing, Professor 3)

## 🏠 Página Inicial (Home)

- [ ] Acessar http://localhost:8080/
- [ ] Verificar se todos os cursos aparecem
- [ ] Verificar cards com:
  - [ ] Imagem do curso
  - [ ] Nome do curso
  - [ ] Categoria (badge)
  - [ ] Nome do professor
  - [ ] Datas de início e fim
  - [ ] Botão "Ver Detalhes"
- [ ] Verificar se menu tem todas as categorias
- [ ] Clicar em "Todos os Cursos" (deve mostrar tudo)

## 🔍 Filtro por Categoria

- [ ] Clicar em uma categoria no menu
- [ ] Verificar se mostra apenas cursos daquela categoria
- [ ] Verificar destaque visual na categoria selecionada
- [ ] Testar com diferentes categorias
- [ ] Voltar para "Todos os Cursos"

## 🔎 Sistema de Busca

- [ ] Digitar nome parcial de curso no campo de busca
- [ ] Clicar em "Buscar"
- [ ] Verificar se encontra cursos corretos
- [ ] Testar busca case-insensitive (maiúsculas/minúsculas)
- [ ] Buscar curso que não existe
- [ ] Verificar mensagem "Nenhum curso encontrado"
- [ ] Limpar busca e voltar

## 📄 Detalhes do Curso

- [ ] Clicar em "Ver Detalhes" em um curso
- [ ] Verificar se mostra:
  - [ ] Imagem grande
  - [ ] Nome do curso
  - [ ] Categoria
  - [ ] Nome do professor
  - [ ] Email do professor
  - [ ] Data de início formatada (dd/MM/yyyy)
  - [ ] Data final formatada (dd/MM/yyyy)
  - [ ] Descrição completa
- [ ] Clicar em "Voltar para Home"
- [ ] Clicar em "Ver mais cursos de [categoria]"

## 🎨 Interface e Design

- [ ] Verificar se cores estão consistentes
- [ ] Testar hover nos cards (deve elevar)
- [ ] Testar hover nos botões
- [ ] Verificar animações suaves
- [ ] Headers com gradiente roxo
- [ ] Ícones nos botões
- [ ] Imagens com bordas arredondadas

## 📱 Responsividade

- [ ] Pressionar F12 (DevTools)
- [ ] Ativar modo responsivo
- [ ] Testar em Mobile (375px)
- [ ] Testar em Tablet (768px)
- [ ] Testar em Desktop (1200px+)
- [ ] Verificar se:
  - [ ] Menu se adapta
  - [ ] Cards reorganizam
  - [ ] Tabelas têm scroll horizontal
  - [ ] Formulários ficam legíveis

## ✏️ Validações

### Professores:
- [ ] Tentar salvar sem nome (deve dar erro)
- [ ] Tentar salvar sem email (deve dar erro)
- [ ] Tentar salvar com email inválido (deve dar erro)
- [ ] Verificar mensagens de erro em vermelho

### Categorias:
- [ ] Tentar salvar sem nome (deve dar erro)

### Cursos:
- [ ] Tentar salvar sem nome (deve dar erro)
- [ ] Tentar salvar sem descrição (deve dar erro)
- [ ] Tentar salvar sem categoria (deve dar erro)
- [ ] Tentar salvar sem professor (deve dar erro)
- [ ] Tentar salvar sem data início (deve dar erro)
- [ ] Tentar salvar sem data final (deve dar erro)

## 🔗 Navegação

- [ ] Menu admin sempre visível
- [ ] Links funcionando corretamente
- [ ] Botão "Home" leva à página inicial
- [ ] Botões "Voltar" funcionando
- [ ] Botões "Cancelar" em formulários

## 🗑️ Exclusões

- [ ] Confirmar mensagem "Tem certeza..." ao excluir
- [ ] Clicar em "Cancelar" não exclui
- [ ] Clicar em "OK" exclui
- [ ] Registro removido da lista
- [ ] Testar exclusão em cascata (se necessário)

## 🐛 Testes de Erro

- [ ] Acessar ID inexistente: /curso/99999
- [ ] Verificar tratamento de erro
- [ ] Testar campos muito longos
- [ ] Testar caracteres especiais
- [ ] Testar datas inválidas

## 🎥 Preparação para Vídeo

- [ ] Limpar dados de teste
- [ ] Popular com dados bonitos
- [ ] Usar imagens de qualidade
- [ ] Testar fluxo completo 2-3 vezes
- [ ] Preparar roteiro
- [ ] Verificar áudio do microfone
- [ ] Abrir navegador limpo (sem abas)

## 📊 Checklist Final

- [ ] Todas as 3 etapas implementadas
- [ ] CRUD funcionando 100%
- [ ] Relacionamentos corretos
- [ ] Interface bonita e profissional
- [ ] Busca funcionando
- [ ] Filtros funcionando
- [ ] Detalhes completos
- [ ] Responsivo
- [ ] Sem erros no console
- [ ] Código organizado
- [ ] README completo

---

## 💯 Pontuação Estimada

- **Etapa 1** (CRUD Professor/Categoria): ✅
- **Etapa 2** (CRUD Curso + Relacionamentos): ✅
- **Etapa 3** (Interface + Funcionalidades): ✅

**Status:** Pronto para entrega! 🎉

---

**Data de Entrega:** 30/09 às 23h59
**Formato:** Vídeo demonstrativo

Boa sorte! 🚀
