<div align="center">

# 🛒 MercadoSys

### Sistema de gerenciamento de supermercado em Java + MySQL

Cadastro de produtos, controle de estoque, frente de caixa e histórico de vendas,<br>
tudo pelo terminal, com arquitetura em camadas e orientação a objetos.

<br>

![Java](https://img.shields.io/badge/Java_21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![XAMPP](https://img.shields.io/badge/XAMPP-FB7A24?style=for-the-badge&logo=xampp&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white)
![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)

![Versão](https://img.shields.io/badge/vers%C3%A3o-1.0.0-2ea44f?style=flat-square)
![Finalidade](https://img.shields.io/badge/finalidade-educacional-blue?style=flat-square)
![Interface](https://img.shields.io/badge/interface-terminal-black?style=flat-square&logo=gnubash&logoColor=white)
![POO](https://img.shields.io/badge/POO-heran%C3%A7a_%2B_polimorfismo-orange?style=flat-square)

</div>

---

## 📌 Sumário

- [Sobre o projeto](#-sobre-o-projeto)
- [Funcionalidades](#-funcionalidades)
- [Ferramentas utilizadas](#-ferramentas-utilizadas)
- [Arquitetura](#-arquitetura)
- [Herança e polimorfismo](#-herança-e-polimorfismo)
- [Estrutura do projeto](#-estrutura-do-projeto)
- [Banco de dados](#-banco-de-dados)
- [Regras de negócio](#-regras-de-negócio)
- [Pré-requisitos](#-pré-requisitos)
- [Como executar](#-como-executar)
- [Utilização](#-utilização)
- [Testes](#-testes)
- [Melhorias futuras](#-melhorias-futuras)
- [Autores](#-autores)

---

## 📖 Sobre o projeto

O **MercadoSys** organiza as operações do dia a dia de um supermercado: categorias, produtos, estoque, vendas no caixa e consulta ao histórico. As regras de negócio ficam em Java e os dados são guardados em um banco **MySQL**, executado localmente pelo **XAMPP**.

O projeto foi construído com foco em **programação orientada a objetos**, **banco de dados relacional** e **organização em camadas**. É a segunda implementação do MercadoSys: a primeira foi feita em Python, o que permite comparar as duas linguagens resolvendo o mesmo problema.

---

## ✨ Funcionalidades

| Módulo | O que faz |
|---|---|
| 📁 **Categorias** | Cadastrar, listar e pesquisar categorias por nome |
| 📦 **Produtos** | Cadastrar (com preços, código de barras e estoque mínimo), listar e pesquisar por código ou nome |
| 📊 **Estoque** | Registrar entradas, saídas e ajustes, com histórico completo de movimentações por produto |
| 🛒 **Frente de caixa** | Montar o carrinho, ver subtotais e total, pagar em **dinheiro**, **PIX** ou **cartão** (simulado), calcular troco e baixar o estoque automaticamente |
| 📜 **Histórico de vendas** | Listar todas as vendas e consultar os detalhes de cada uma (itens, pagamento, troco) |

---

## 🧰 Ferramentas utilizadas

<div align="center">

![Java](https://img.shields.io/badge/Java_21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![XAMPP](https://img.shields.io/badge/XAMPP-FB7A24?style=for-the-badge&logo=xampp&logoColor=white)
![phpMyAdmin](https://img.shields.io/badge/phpMyAdmin-6C78AF?style=for-the-badge&logo=phpmyadmin&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white)
![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)
![VS Code](https://img.shields.io/badge/VS_Code-007ACC?style=for-the-badge&logo=visualstudiocode&logoColor=white)
![Linux](https://img.shields.io/badge/Linux-FCC624?style=for-the-badge&logo=linux&logoColor=black)

</div>

| Ferramenta | Para que é usada |
|---|---|
| **Java 21** | Linguagem principal e regras de negócio |
| **JDBC + MySQL Connector/J** | Comunicação entre o Java e o banco de dados |
| **MySQL** | Banco de dados relacional |
| **XAMPP** | Servidor MySQL local |
| **phpMyAdmin** | Importação e consulta do banco pelo navegador |
| **Maven** | Gerenciamento de dependências e compilação |
| **Git e GitHub** | Controle de versão e hospedagem do código |
| **VS Code / Linux** | Ambiente de desenvolvimento |

---

## 🧱 Arquitetura

O sistema é dividido em camadas, e cada uma tem uma única responsabilidade. O usuário só conversa com as **visões**, e as visões só conversam com os **serviços**.

```mermaid
flowchart LR
    U([👤 Usuário]) --> V["🖥 Visões<br/>telas do terminal"]
    V --> S["⚙️ Serviços<br/>regras de negócio"]
    S --> R["🗃 Repositórios<br/>consultas JDBC"]
    R --> B[("🐬 MySQL<br/>XAMPP")]
    M["📦 Modelos e Pagamentos<br/>dados do sistema"] -.- V
    M -.- S
    M -.- R
```

| Camada | Responsabilidade |
|---|---|
| **Visões** | Menus, leitura do teclado e exibição dos dados |
| **Serviços** | Validações e regras de negócio (estoque, pagamento, venda) |
| **Repositórios** | Comandos SQL e conversão das linhas do banco em objetos |
| **Modelos** | Representação das entidades (`Produto`, `Venda`, ...) |
| **Pagamentos** | Formas de pagamento e suas regras de troco |
| **Banco** | Conexão com o MySQL |

---

## 🧬 Herança e polimorfismo

O projeto usa classes-mãe para guardar o que é comum, e as classes filhas escrevem apenas o que é diferente. Isso eliminou a repetição de código entre as camadas.

| Classe-mãe | O que concentra | Filhas |
|---|---|---|
| `Entidade` | o `id` de tudo que é salvo no banco | todos os modelos |
| `Repositorio<T>` | código JDBC (consultar, inserir, atualizar) | os 5 repositórios |
| `Servico` | `validar(...)` e `limparTexto(...)` | os 4 serviços |
| `MenuVisao` | laço do menu, leitura de dados e formatação | as telas e o `MercadoSys` |
| `FormaPagamento` | regra de pagamento (valor exato por padrão) | `Dinheiro`, `Pix`, `Cartao` |

### Exemplo: formas de pagamento

A frente de caixa não sabe qual forma foi escolhida. Ela apenas pergunta, e cada classe responde do seu jeito (**polimorfismo**). O `Dinheiro` sobrescreve a regra padrão, enquanto `Pix` e `Cartao` herdam o valor exato.

```mermaid
classDiagram
    class FormaPagamento {
        <<abstract>>
        -String nome
        +getNome() String
        +pedeValorRecebido() boolean
        +calcularTroco(total, valorRecebido) long
    }
    class Dinheiro {
        +pedeValorRecebido() boolean
        +calcularTroco(total, valorRecebido) long
    }
    class Pix
    class Cartao
    FormaPagamento <|-- Dinheiro
    FormaPagamento <|-- Pix
    FormaPagamento <|-- Cartao
```

### Exemplo: telas

Cada tela só informa o título, as opções e o que fazer em cada uma. O menu principal também é uma `MenuVisao` e abre as demais.

```mermaid
classDiagram
    class MenuVisao {
        <<abstract>>
        #titulo() String
        #opcoes()
        #executar(opcao)
        +exibirMenu()
    }
    MenuVisao <|-- MercadoSys
    MenuVisao <|-- CategoriaVisao
    MenuVisao <|-- ProdutoVisao
    MenuVisao <|-- EstoqueVisao
    MenuVisao <|-- VendaVisao
    MenuVisao <|-- HistoricoVendaVisao
```

---

## 📂 Estrutura do projeto

```text
mercadosys-java/
│
├── pom.xml
├── README.md
│
├── banco/
│   ├── mercadosys.sql          ← cria o banco e as tabelas
│   └── dados_exemplo.sql       ← produtos de teste (opcional)
│
└── src/main/java/br/com/mercadosys/
    ├── MercadoSys.java         ← ponto de entrada e menu principal
    ├── banco/                  ← Conexao
    ├── modelos/                ← Entidade + Categoria, Produto, MovimentacaoEstoque, Venda, ItemVenda
    ├── pagamentos/             ← FormaPagamento + Dinheiro, Pix, Cartao
    ├── repositorios/           ← Repositorio + um por modelo
    ├── servicos/               ← Servico + Categoria, Produto, Estoque, Venda
    └── visoes/                 ← MenuVisao + Categoria, Produto, Estoque, Venda, HistoricoVenda
```

---

## 💾 Banco de dados

O banco `mercadosys` roda no **MySQL do XAMPP** e é criado pelo script `banco/mercadosys.sql`.

```mermaid
erDiagram
    CATEGORIAS ||--o{ PRODUTOS : possui
    PRODUTOS ||--o{ MOVIMENTACOES_ESTOQUE : registra
    PRODUTOS ||--o{ ITENS_VENDA : "é vendido em"
    VENDAS ||--|{ ITENS_VENDA : "contém"

    CATEGORIAS {
        int id PK
        string nome UK
        string descricao
    }
    PRODUTOS {
        int id PK
        int categoria_id FK
        string nome
        string codigo_barras UK
        bigint preco_custo_centavos
        bigint preco_venda_centavos
        bigint quantidade_estoque_milesimos
        bigint estoque_minimo_milesimos
        int ativo
    }
    MOVIMENTACOES_ESTOQUE {
        int id PK
        int produto_id FK
        string tipo
        bigint quantidade_milesimos
        datetime data_criacao
    }
    VENDAS {
        int id PK
        bigint total_centavos
        string forma_pagamento
        bigint valor_recebido_centavos
        bigint troco_centavos
        datetime data_criacao
    }
    ITENS_VENDA {
        int id PK
        int venda_id FK
        int produto_id FK
        bigint quantidade_milesimos
        bigint preco_unitario_centavos
        bigint subtotal_centavos
    }
```

**Como os valores são guardados**

| Tipo de dado | Armazenamento | Exemplo |
|---|---|---|
| 💰 Dinheiro | centavos inteiros (evita erros de arredondamento) | R$ 5,50 → `550` |
| ⚖️ Quantidade | milésimos (permite produtos vendidos por peso) | 1,500 kg → `1500` |

---

## 📐 Regras de negócio

- Quantidades e valores inválidos são recusados.
- Não é possível dar saída em estoque maior que o disponível.
- Não é possível adicionar ao carrinho mais do que existe em estoque, considerando o que já está no carrinho.
- Não é possível finalizar uma venda com carrinho vazio.
- **Dinheiro:** o valor recebido deve cobrir o total, e o troco é calculado automaticamente.
- **PIX e cartão:** o valor informado deve ser exatamente o total da venda.
- Se o pagamento falhar, o cliente continua no **mesmo carrinho** e pode tentar de novo.
- A baixa de estoque só ocorre para produtos **ativos**.

### 🔒 Transações

A finalização da venda (registro da venda, baixa de estoque e gravação dos itens) e as movimentações de estoque são executadas em **transações**. Se qualquer etapa falhar, é feito `rollback` e nada fica salvo pela metade.

---

## 🔧 Pré-requisitos

| Item | Versão |
|---|---|
| ☕ JDK | 21 ou superior |
| 🧱 Apache Maven | 3.8 ou superior |
| 🐬 XAMPP (módulo MySQL) | ou outro servidor MySQL/MariaDB |
| 🌿 Git | qualquer versão recente |

O driver MySQL Connector/J é baixado automaticamente pelo Maven.

---

## 🚀 Como executar

### 1. Clonar o repositório

```bash
git clone https://github.com/LuanStack/mercadosys-java.git
cd mercadosys-java
```

### 2. Criar o banco de dados

1. Abra o painel do **XAMPP** e inicie o **MySQL**.
2. Acesse `http://localhost/phpmyadmin`.
3. Clique em **Importar**, selecione `banco/mercadosys.sql` e confirme.
4. *(Opcional)* Importe também `banco/dados_exemplo.sql` para ter categorias e produtos de teste.

> 💡 A conexão usa o padrão do XAMPP: `localhost:3306`, usuário `root` e senha vazia.
> Se o seu MySQL tiver senha, altere a constante `SENHA` em `src/main/java/br/com/mercadosys/banco/Conexao.java`.

### 3. Compilar

```bash
mvn clean compile
```

### 4. Executar

**Linux / macOS**

```bash
java -cp "target/classes:$HOME/.m2/repository/com/mysql/mysql-connector-j/8.4.0/mysql-connector-j-8.4.0.jar" br.com.mercadosys.MercadoSys
```

**Windows (Prompt de Comando)**

```bat
java -cp "target/classes;%USERPROFILE%\.m2\repository\com\mysql\mysql-connector-j\8.4.0\mysql-connector-j-8.4.0.jar" br.com.mercadosys.MercadoSys
```

Se o MySQL estiver desligado ou o banco não tiver sido importado, o sistema avisa e encerra.

---

## 💻 Utilização

Ao iniciar, o sistema confirma a conexão com o MySQL e mostra o menu principal:

```text
Conectado ao MySQL com sucesso!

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

<details>
<summary><b>🧾 Exemplo de venda finalizada (clique para abrir)</b></summary>

<br>

Vendendo 2 unidades de "Refrigerante Cola 2L" (dados de exemplo) e pagando em dinheiro:

```text
=============================================
              VENDA FINALIZADA
=============================================
Número da venda: 1
Total: R$ 18,98
Pagamento: DINHEIRO
Valor recebido: R$ 20,00
Troco: R$ 1,02
=============================================
```

</details>

| Opção | O que acontece |
|---|---|
| **1 - Categorias** | Cadastrar, listar e pesquisar categorias |
| **2 - Produtos** | Cadastrar, listar e pesquisar produtos |
| **3 - Estoque** | Entradas, saídas, ajustes e consulta de movimentações |
| **4 - Frente de caixa** | Nova venda: carrinho, forma de pagamento e recibo |
| **5 - Histórico** | Lista de vendas e detalhes por número da venda |

---

## 🧪 Testes

A validação do projeto foi feita por compilação com o Maven e por testes funcionais manuais dos módulos. Cenários cobertos:

- Cadastro e consulta de categorias e produtos
- Movimentações e validação de estoque
- Composição do carrinho, subtotais e total
- Pagamentos em dinheiro, PIX e cartão, incluindo troco
- Registro da venda e baixa automática do estoque
- Consulta do histórico de vendas

---

## 🔮 Melhorias futuras

- [ ] Interface gráfica
- [ ] Autenticação de usuários e níveis de acesso
- [ ] Relatórios gerenciais e indicadores de vendas
- [ ] Testes automatizados
- [ ] Integração com meios reais de pagamento
- [ ] Exportação de relatórios em PDF e planilhas
- [ ] Filtros avançados no histórico
- [ ] Alerta de produtos abaixo do estoque mínimo

---

## 👥 Autores

**Luan Moraes · Lucas Coelho · Lucas Mariano**

Desenvolvimento de Sistemas. Projeto educacional que aplica programação orientada a objetos, arquitetura em camadas, banco de dados relacional e desenvolvimento de aplicações Java.

[![GitHub](https://img.shields.io/badge/GitHub-LuanStack-181717?style=flat-square&logo=github&logoColor=white)](https://github.com/LuanStack)
[![Repositório](https://img.shields.io/badge/Reposit%C3%B3rio-mercadosys--java-4479A1?style=flat-square&logo=git&logoColor=white)](https://github.com/LuanStack/mercadosys-java)

<div align="center">
<br>

Feito com ☕ e muito Java

</div>
