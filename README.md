# 📋 Sistema de Gestão de Projetos e Equipes

> Sistema desktop desenvolvido em Java com JavaFX para gerenciamento completo de projetos, equipes, tarefas e usuários, com geração de relatórios integrada.

---

## ⚙️ Funcionalidades

- **Gestão de Usuários:** Cadastro com perfis diferenciados (Administrador, Gerente e Colaborador), controle de acesso por login e senha.
- **Gestão de Projetos:** Criação e acompanhamento de projetos com data de início, prazo, status e gerente responsável.
- **Gestão de Equipes:** Cadastro de equipes com adição e remoção de membros de forma organizada.
- **Alocação de Equipes:** Vinculação de equipes a projetos específicos.
- **Gestão de Tarefas:** Criação de tarefas com prazo, status, responsável e projeto associado.
- **Relatórios:** Geração de relatórios para acompanhamento do andamento dos projetos.

---

## 💻 Tecnologias Utilizadas

- **Linguagem:** Java (JDK 17+)
- **Interface Gráfica:** JavaFX
- **Arquitetura:** MVC (Model - View - Controller)
- **Paradigma:** Programação Orientada a Objetos (POO)
- **Versionamento:** Git e GitHub

---

## 📂 Estrutura do Projeto

```
src/
├── model/
│   ├── Usuario.java          # Entidade de usuário com perfis de acesso
│   ├── Projeto.java          # Entidade de projeto com status e gerente
│   ├── Equipe.java           # Entidade de equipe com lista de membros
│   ├── Tarefa.java           # Entidade de tarefa vinculada a projeto
│   └── AlocacaoProjeto.java  # Associação entre projetos e equipes
├── controller/               # Lógica de controle das telas
├── service/                  # Regras de negócio
└── ui/                       # Interfaces gráficas (JavaFX)
```

---

## 🚀 Como Executar

1. Clone o repositório:
```bash
git clone https://github.com/kamillyreb/Gestao_Projetos.git
```

2. Abra o projeto em sua IDE de preferência (IntelliJ IDEA, Eclipse ou VS Code).

3. Certifique-se de ter o **JDK 17+** e o **JavaFX SDK** configurados.

4. Execute o arquivo principal para iniciar o sistema.

---

## 👥 Equipe

Projeto desenvolvido como requisito de avaliação para a disciplina de **Soluções Computacionais**.

| Nome |
|------|
| Andressa Evellin Lemes Dos Santos |
| Gabriel Pereira Da Costa |
| Lorena Souza Silva |
| Kamilly Pinto Rebelo |
| Mateus dos Santos Dias |
| Mikaelly Luiza Coelho |

