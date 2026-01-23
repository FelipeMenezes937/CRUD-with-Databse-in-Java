# Sistema de Cadastro de Clientes – Java, JDBC e PostgreSQL

Este projeto é uma aplicação de console desenvolvida em Java, utilizando JDBC para comunicação com banco de dados PostgreSQL. O sistema tem como objetivo realizar o gerenciamento de cadastros de clientes, permitindo operações básicas de CRUD (Create, Read, Update e Delete).

O projeto foi desenvolvido com foco em prática de persistência de dados e integração entre Java e banco de dados relacional.

---

## Funcionalidades

- Cadastrar clientes (nome e idade)
- Listar todos os clientes cadastrados
- Editar dados de um cliente existente
- Excluir cliente pelo ID
- Interação via terminal
- Persistência dos dados em banco PostgreSQL

---

## Tecnologias Utilizadas

- Java
- JDBC
- PostgreSQL

---

## Estrutura da Tabela no Banco de Dados

```sql
CREATE TABLE public.tab_cadastro (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    idade INT NOT NULL
);
```
## Como Executar o Projeto

### Pré-requisitos

- Java JDK instalado
- PostgreSQL instalado e em execução
- Driver JDBC do PostgreSQL configurado no projeto
- IDE Java ou execução via terminal

### Passos

1. Clone o repositório:
   ```bash
   git clone https://github.com/FelipeMenezes937/CRUD-with-Database-in-Java.git


2. Configure a classe FabricaConexao com os dados de acesso ao banco: 
URL

- Usuário

- Senha

3. Crie a tabela no banco de dados utilizando o script SQL

4. Execute a classe SistemaCadastro


---

## Observações Técnicas

- Separação entre lógica de aplicação e acesso a dados
- Persistência realizada via JDBC
- Aplicação executada em ambiente de console

---
## Autor

Projeto desenvolvido para fins de estudo e prática em Java, JDBC e PostgreSQL.
