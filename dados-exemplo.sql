-- Script SQL para popular o banco de dados com dados de exemplo
-- Execute este script após iniciar a aplicação pela primeira vez

-- Inserir Categorias
INSERT INTO categorias (nome) VALUES 
('Programação'),
('Design'),
('Marketing'),
('Negócios'),
('Desenvolvimento Web'),
('Banco de Dados'),
('Mobile');

-- Inserir Professores
INSERT INTO professores (nome, email, imagem) VALUES 
('Carlos Silva', 'carlos.silva@email.com', 'https://i.pravatar.cc/150?img=12'),
('Ana Santos', 'ana.santos@email.com', 'https://i.pravatar.cc/150?img=5'),
('João Oliveira', 'joao.oliveira@email.com', 'https://i.pravatar.cc/150?img=33'),
('Maria Costa', 'maria.costa@email.com', 'https://i.pravatar.cc/150?img=9'),
('Pedro Souza', 'pedro.souza@email.com', 'https://i.pravatar.cc/150?img=15');

-- Inserir Cursos
INSERT INTO cursos (nome, descricao, data_inicio, data_final, imagem, professor_id, categoria_id) VALUES 
(
    'Java Completo - Do Zero ao Profissional',
    'Aprenda Java do básico ao avançado. Curso completo que cobre desde a sintaxe básica até conceitos avançados de orientação a objetos, Spring Framework, JPA/Hibernate e desenvolvimento de APIs REST. Ideal para quem quer se tornar um desenvolvedor Java completo.',
    '2025-01-15',
    '2025-06-30',
    'https://images.unsplash.com/photo-1517694712202-14dd9538aa97?w=500',
    1,
    1
),
(
    'Python para Data Science',
    'Domine Python focado em análise de dados e ciência de dados. Aprenda pandas, numpy, matplotlib, scikit-learn e muito mais. Desenvolva projetos práticos e construa seu portfólio em Data Science.',
    '2025-02-01',
    '2025-07-31',
    'https://images.unsplash.com/photo-1526374965328-7f61d4dc18c5?w=500',
    2,
    1
),
(
    'UI/UX Design Moderno',
    'Aprenda a criar interfaces incríveis e experiências de usuário memoráveis. Curso completo de design de interfaces com Figma, Adobe XD, princípios de UX, prototipagem e design system. Projetos práticos do início ao fim.',
    '2025-01-20',
    '2025-05-20',
    'https://images.unsplash.com/photo-1561070791-2526d30994b5?w=500',
    3,
    2
),
(
    'Marketing Digital Completo',
    'Domine as estratégias de marketing digital: SEO, Google Ads, Facebook Ads, Instagram Marketing, Email Marketing, Marketing de Conteúdo e Analytics. Aprenda a criar campanhas de sucesso e aumentar suas vendas online.',
    '2025-02-10',
    '2025-08-10',
    'https://images.unsplash.com/photo-1460925895917-afdab827c52f?w=500',
    4,
    3
),
(
    'Gestão de Projetos Ágeis',
    'Aprenda metodologias ágeis: Scrum, Kanban, Lean. Preparatório para certificações PSM e PSPO. Gerencie projetos de forma eficiente, lidere equipes e entregue valor continuamente.',
    '2025-03-01',
    '2025-06-30',
    'https://images.unsplash.com/photo-1454165804606-c3d57bc86b40?w=500',
    5,
    4
),
(
    'Desenvolvimento Web Full Stack',
    'Torne-se um desenvolvedor Full Stack completo. HTML5, CSS3, JavaScript, React, Node.js, Express, MongoDB. Construa aplicações web modernas do zero, deploy na nuvem e muito mais.',
    '2025-01-10',
    '2025-12-31',
    'https://images.unsplash.com/photo-1498050108023-c5249f4df085?w=500',
    1,
    5
),
(
    'Banco de Dados SQL e NoSQL',
    'Domine bancos de dados relacionais (MySQL, PostgreSQL) e NoSQL (MongoDB, Redis). Modelagem, queries avançadas, performance, indexação e melhores práticas.',
    '2025-02-15',
    '2025-07-15',
    'https://images.unsplash.com/photo-1544383835-bda2bc66a55d?w=500',
    2,
    6
),
(
    'Desenvolvimento de Apps Mobile',
    'Crie aplicativos mobile nativos e híbridos. React Native, Flutter, Firebase, APIs REST, publicação nas lojas. Desenvolva apps completos do zero.',
    '2025-03-15',
    '2025-09-15',
    'https://images.unsplash.com/photo-1512941937669-90a1b58e7e9c?w=500',
    3,
    7
),
(
    'JavaScript Moderno - ES6+',
    'Domine JavaScript moderno com ES6+, async/await, promises, modules, e muito mais. Aprenda as últimas features da linguagem e boas práticas de desenvolvimento.',
    '2025-02-20',
    '2025-06-20',
    'https://images.unsplash.com/photo-1579468118864-1b9ea3c0db4a?w=500',
    1,
    1
),
(
    'Design Gráfico Profissional',
    'Aprenda design gráfico do zero: Adobe Photoshop, Illustrator, InDesign. Crie logotipos, identidade visual, materiais impressos e digitais. Portfólio profissional garantido.',
    '2025-01-25',
    '2025-06-25',
    'https://images.unsplash.com/photo-1626785774573-4b799315345d?w=500',
    4,
    2
);
