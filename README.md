
# 🛒 MercadoSys Java

Sistema de gerenciamento de supermercado desenvolvido em Java, com persistência de dados em SQLite e arquitetura organizada em camadas.

O MercadoSys tem como finalidade gerenciar operações essenciais de um estabelecimento comercial, incluindo cadastro de categorias e produtos, controle de estoque, registro de vendas e consulta do histórico de operações.

Este projeto também representa uma segunda implementação do MercadoSys, originalmente desenvolvido em Python, permitindo comparar a aplicação de diferentes linguagens de programação na resolução de um mesmo problema.

---

## 📌 Sumário

- [Sobre o projeto](#-sobre-o-projeto)
- [Funcionalidades](#-funcionalidades)
- [Tecnologias utilizadas](#-tecnologias-utilizadas)
- [Arquitetura do sistema](#-arquitetura-do-sistema)
- [Estrutura do projeto](#-estrutura-do-projeto)
- [Banco de dados](#-banco-de-dados)
- [Regras de negócio](#-regras-de-negócio)
- [Pré-requisitos](#-pré-requisitos)
- [Instalação](#-instalação)
- [Execução](#-execução)
- [Utilização](#-utilização)
- [Testes](#-testes)
- [Versão Python](#-versão-python)
- [Melhorias futuras](#-melhorias-futuras)
- [Autor](#-autor)

---

## 📖 Sobre o projeto

O MercadoSys é uma aplicação de gerenciamento comercial executada pelo terminal, desenvolvida com o objetivo de organizar e controlar operações comuns de um supermercado.

O sistema utiliza Java para implementar as regras de negócio e SQLite para armazenar as informações de maneira persistente.

A aplicação foi estruturada utilizando separação de responsabilidades, distribuindo as operações entre modelos, repositórios, serviços e visões.

O desenvolvimento também busca aplicar conceitos importantes da programação orientada a objetos, manipulação de banco de dados, tratamento de exceções e organização de projetos Java.

---

## ⚙️ Funcionalidades

### 📁 Gerenciamento de categorias

- Cadastro de categorias.
- Consulta de categorias cadastradas.
- Organização dos produtos por categoria.

### 📦 Gerenciamento de produtos

- Cadastro de produtos.
- Consulta de produtos.
- Associação entre produtos e categorias.
- Controle de informações comerciais.
- Gerenciamento de disponibilidade dos produtos.

### 📊 Controle de estoque

- Registro de entradas de mercadorias.
- Registro de saídas de mercadorias.
- Realização de ajustes de estoque.
- Consulta da quantidade disponível.
- Registro do histórico de movimentações.
- Validação de disponibilidade antes das operações.

### 🛒 Frente de caixa

- Consulta de produtos disponíveis.
- Adição de produtos ao carrinho.
- Definição de quantidades.
- Cálculo de subtotais.
- Cálculo do valor total da compra.
- Seleção da forma de pagamento.
- Pagamento em dinheiro, PIX ou cartão (simulado).
- Cálculo automático de troco.
- Finalização e registro da venda.
- Atualização automática do estoque.

### 📜 Histórico de vendas

- Listagem das vendas registradas.
- Consulta de vendas por identificador.
- Visualização dos produtos vendidos.
- Consulta de quantidades e subtotais.
- Visualização da forma de pagamento.
- Consulta do valor recebido e do troco.

---

## 💻 Tecnologias utilizadas

| Tecnologia | Aplicação |
|---|---|
| Java 25 | Linguagem principal |
| SQLite | Banco de dados relacional |
| SQLite JDBC | Conexão entre Java e SQLite |
| Maven | Gerenciamento e compilação do projeto |
| SQL | Definição e manipulação dos dados |
| Git | Controle de versão |
| GitHub | Hospedagem do repositório |
| Visual Studio Code | Ambiente de desenvolvimento |
| Linux | Ambiente de desenvolvimento e execução |

---

## 🏗️ Arquitetura do sistema

O projeto utiliza uma arquitetura organizada em camadas, buscando separar as responsabilidades e facilitar a manutenção do código.

### Organização das camadas

| Camada | Responsabilidade |
|---|---|
| Modelos | Representação das entidades do sistema |
| Repositórios | Comunicação com o banco de dados |
| Serviços | Implementação das regras de negócio |
| Visões | Interface de interação com o usuário |
| Banco | Conexão e inicialização do banco de dados |

### Fluxo de funcionamento

```text
           USUÁRIO
              |
              v
          VISÕES
              |
              v
          SERVIÇOS
              |
              v
         REPOSITÓRIOS
              |
              v
          SQLITE
```

Os modelos são utilizados para representar e transportar os dados entre as diferentes camadas.

Essa organização reduz o acoplamento entre as responsabilidades e facilita futuras alterações no sistema.

---

## 📂 Estrutura do projeto

```text
mercadosys-java/
│
├── .gitignore
├── pom.xml
├── README.md
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── br/com/mercadosys/
│   │   │       │
│   │   │       ├── MercadoSys.java
│   │   │       │
│   │   │       ├── banco/
│   │   │       │   ├── Conexao.java
│   │   │       │   └── InicializadorBanco.java
│   │   │       │
│   │   │       ├── modelos/
│   │   │       │   ├── Categoria.java
│   │   │       │   ├── Produto.java
│   │   │       │   ├── MovimentacaoEstoque.java
│   │   │       │   ├── Venda.java
│   │   │       │   └── ItemVenda.java
│   │   │       │
│   │   │       ├── repositorios/
│   │   │       │   ├── CategoriaRepositorio.java
│   │   │       │   ├── ProdutoRepositorio.java
│   │   │       │   ├── MovimentacaoEstoqueRepositorio.java
│   │   │       │   ├── VendaRepositorio.java
│   │   │       │   └── ItemVendaRepositorio.java
│   │   │       │
│   │   │       ├── servicos/
│   │   │       │   ├── CategoriaServico.java
│   │   │       │   ├── ProdutoServico.java
│   │   │       │   ├── EstoqueServico.java
│   │   │       │   └── VendaServico.java
│   │   │       │
│   │   │       └── visoes/
│   │   │           ├── CategoriaVisao.java
│   │   │           ├── ProdutoVisao.java
│   │   │           ├── EstoqueVisao.java
│   │   │           ├── VendaVisao.java
│   │   │           └── HistoricoVendaVisao.java
│   │   │
│   │   └── resources/
│   │       └── esquema.sql
│   │
│   └── test/
│       └── java/
│           └── br/com/mercadosys/
│
└── mercadosys.db
```

---

## 🗄️ Banco de dados

O MercadoSys utiliza SQLite como sistema gerenciador de banco de dados.

O armazenamento é realizado localmente, por meio de um arquivo de banco de dados, sem necessidade de configurar um servidor externo.

### Tabelas principais

| Tabela | Descrição |
|---|---|
| `categorias` | Armazena as categorias dos produtos |
| `produtos` | Armazena os produtos e suas informações |
| `movimentacoes_estoque` | Registra as movimentações de estoque |
| `vendas` | Armazena os registros das vendas |
| `itens_venda` | Armazena os produtos pertencentes a cada venda |

### Relacionamentos

- Um produto pode estar associado a uma categoria.
- Uma movimentação de estoque está relacionada a um produto.
- Uma venda pode possuir vários itens.
- Cada item de venda está associado a um produto.

### Armazenamento de valores

Para evitar problemas comuns de precisão em operações monetárias, os valores financeiros são armazenados em centavos inteiros.

As quantidades são armazenadas em milésimos, permitindo representar unidades fracionadas.

---

## 📐 Regras de negócio

O sistema implementa validações para preservar a consistência das operações.

Entre elas:

- Impedir o registro de quantidades inválidas.
- Impedir saídas de estoque superiores à quantidade disponível.
- Validar a disponibilidade dos produtos durante a venda.
- Impedir a finalização de carrinhos vazios.
- Validar as formas de pagamento aceitas.
- Exigir valor suficiente para pagamentos em dinheiro.
- Calcular automaticamente o troco.
- Atualizar o estoque após a confirmação da venda.

### Transações no banco de dados

A finalização de uma venda utiliza transações SQL para agrupar operações relacionadas.

O registro da venda, a atualização do estoque e o armazenamento dos itens são executados dentro da mesma transação.

Dessa forma, se uma operação falhar antes da confirmação, o sistema pode realizar o rollback para evitar registros parcialmente concluídos.

---

## 🔧 Pré-requisitos

Para executar o projeto, são necessárias as seguintes ferramentas:

- Java Development Kit (JDK) 25 ou superior.
- Apache Maven 3.8 ou superior.
- Git.
- Terminal ou ambiente de desenvolvimento compatível.

O driver SQLite JDBC é gerenciado como dependência do projeto pelo Maven.

---

## 📥 Instalação

### 1. Clonar o repositório

```bash
git clone https://github.com/LuanStack/mercadosys-java.git
```

### 2. Acessar a pasta

```bash
cd mercadosys-java
```

### 3. Verificar as versões instaladas

```bash
java -version
```

```bash
mvn -version
```

### 4. Compilar o projeto

```bash
mvn clean compile
```

---

## ▶️ Execução

Após a compilação, execute a aplicação utilizando:

```bash
java -cp "target/classes:$HOME/.m2/repository/org/xerial/sqlite-jdbc/3.50.3.0/sqlite-jdbc-3.50.3.0.jar" br.com.mercadosys.MercadoSys
```

O sistema inicializa o banco de dados e apresenta o menu principal no terminal.

---

## 🖥️ Utilização

Ao iniciar a aplicação, o usuário encontra o seguinte menu:

```text
=============================================
                 MERCADOSYS
=============================================

1 - Gerenciar categorias
2 - Gerenciar produtos
3 - Gerenciar estoque
4 - Frente de caixa
5 - Histórico de vendas
0 - Sair

Escolha uma opção:
```

### Gerenciamento de categorias

Permite cadastrar e consultar as categorias utilizadas na organização dos produtos.

### Gerenciamento de produtos

Permite cadastrar produtos e consultar suas informações comerciais e de estoque.

### Gerenciamento de estoque

Disponibiliza operações de entrada, saída e ajuste de mercadorias, mantendo o registro das movimentações.

### Frente de caixa

Permite iniciar uma venda, selecionar produtos, montar o carrinho e realizar a simulação do pagamento.

### Histórico de vendas

Permite consultar as vendas registradas e visualizar seus respectivos detalhes.

---

## 🧪 Testes e validações

Durante o desenvolvimento, foram realizadas verificações de compilação e testes funcionais dos módulos implementados.

Entre os cenários considerados estão:

- Cadastro e consulta de categorias.
- Cadastro e consulta de produtos.
- Movimentações de estoque.
- Validação de quantidades disponíveis.
- Composição do carrinho de compras.
- Cálculo de valores e subtotais.
- Simulação de formas de pagamento.
- Cálculo de troco.
- Registro de vendas e itens.
- Atualização do estoque após a venda.
- Consulta do histórico de vendas.

A compilação do projeto é realizada por meio do Maven:

```bash
mvn clean compile
```

---

## 🐍 Versão Python

O MercadoSys também possui uma implementação desenvolvida em Python.

As duas versões compartilham a finalidade de gerenciamento comercial, permitindo estudar e comparar diferentes abordagens de desenvolvimento.

A implementação Java utiliza classes, tipagem estática e JDBC para comunicação com o banco de dados.

A implementação Python utiliza os recursos da linguagem para organizar módulos, serviços e operações de persistência.

As duas versões constituem uma oportunidade de estudo sobre programação, arquitetura de software, persistência de dados e regras de negócio.

---

## 🚀 Melhorias futuras

Entre as possibilidades de evolução do MercadoSys estão:

- Desenvolvimento de uma interface gráfica.
- Implementação de autenticação e controle de usuários.
- Criação de diferentes níveis de acesso.
- Geração de relatórios gerenciais.
- Consulta de indicadores de vendas.
- Implementação de testes automatizados.
- Integração com meios reais de pagamento.
- Exportação de relatórios em PDF e planilhas.
- Implementação de filtros avançados no histórico.
- Melhorias na experiência de utilização.

---

## 👨‍💻 Autor

**Luan Moraes| Lucas Coelho| Lucas Mariano**

Desenvolvimento de Sistemas

Projeto desenvolvido com finalidade educacional e prática, aplicando conceitos de programação orientada a objetos, arquitetura em camadas, banco de dados relacional e desenvolvimento de aplicações Java.

GitHub: [LuanStack](https://github.com/LuanStack)

Repositório: [MercadoSys Java](https://github.com/LuanStack/mercadosys-java)

---

<p align="center">
  Desenvolvido por Luan Moraes
</p>
