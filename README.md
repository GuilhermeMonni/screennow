# ScreenNow 

Aplicação Java simples para consulta de filmes em um banco de dados local.

O projeto foi desenvolvido com foco em prática de **JDBC**, **DAO** e **orientação a objetos**, realizando a conexão com o banco, a leitura dos registros da tabela `movies` e o mapeamento desses dados para objetos Java.

## Objetivo

Este sistema busca informações de filmes armazenadas em um banco de dados local e retorna esses dados em forma de objetos da classe `Movie`.

## Tecnologias utilizadas

- Java
- JDBC
- Maven
- MySQL
- IntelliJ IDEA

## Estrutura do projeto

```text
src/
 └── main/
     └── java/
         └── com.screennow/
             ├── conexao/
             │   └── ConnectionFactory.java
             ├── dao/
             │   ├── Movie.java
             │   └── MoviesDao.java
             └── Main.java
```

## Funcionamento

O sistema segue uma estrutura simples:

- `ConnectionFactory`: responsável por criar a conexão com o banco de dados.
- `Movie`: classe modelo que representa os dados de um filme.
- `MoviesDao`: responsável por executar a consulta no banco e transformar cada registro em um objeto `Movie`.
- `Main`: ponto de entrada da aplicação, responsável por chamar o DAO e exibir os dados retornados.

## Exemplo da consulta

A aplicação realiza uma consulta semelhante a esta:

```sql
SELECT * FROM movies;
```

Cada linha retornada pela consulta é convertida em um objeto `Movie` e adicionada a uma lista.

## Exemplo de retorno

Os filmes consultados podem conter informações como:

- ID do filme
- Nome
- Data ou ano de lançamento
- Duração em minutos
- Avaliação

## Como executar

1. Clone este repositório:
```bash
git clone https://github.com/GuilhermeMonni/screennow.git
```

2. Abra o projeto na IDE de sua preferência.

3. Configure o banco de dados local.

4. Ajuste as credenciais de conexão na classe `ConnectionFactory`.

5. Certifique-se de que existe uma tabela `movies` no banco.

6. Execute a classe `Main`.

## Observação

Este projeto foi desenvolvido com fins de estudo e prática de acesso a banco de dados com Java.
