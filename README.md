#  Posto de Combustível API

API REST para gerenciar um posto de combustível: cadastro de tipos de combustível, bombas e registro de abastecimentos.

## Sobre o desafio

Desafio **Java Jr** desenvolvido por **Everton Holanda Lourenço da Silva**.

O projeto **não utiliza DTOs**: os controllers recebem e retornam diretamente as entidades.

## Funcionalidades

- Gerenciamento de tipos de combustível e preço por litro
- Gerenciamento de bombas, cada uma vinculada a um tipo de combustível
- Registro de abastecimentos
- Cálculo automático do valor total (`preço por litro × litros`)
- Consulta do histórico de abastecimentos
- Documentação interativa com Swagger UI

## Tecnologias

- Java 21
- Spring Boot 4.2.1 (Web MVC e Data JPA)
- Hibernate
- H2 Database (persistido em arquivo)
- Lombok
- springdoc-openapi 3.1.1
- Maven

## Arquitetura

```
com.javanauta.posto_combustivel
├── controller        # Endpoints REST
├── service           # Regras de negócio
└── infrastructure
    ├── entities      # Abastecimento, BombasDeCombustivel, TiposDeCombustivel
    └── repository    # Repositórios Spring Data JPA
```

## Como executar

Pré-requisito: JDK 21.

```bash
git clone https://github.com/EvertonHLS13/posto-combustivel.git
cd posto-combustivel
./mvnw spring-boot:run
```

A aplicação sobe em `http://localhost:8080`.

| Recurso | Endereço |
|---|---|
| Swagger UI | http://localhost:8080/swagger-ui.html |
| OpenAPI (JSON) | http://localhost:8080/v3/api-docs |
| Console H2 | http://localhost:8080/h2-console |

Acesso ao H2: URL `jdbc:h2:file:./data/posto_combustivel_db`, usuário `sa`, senha em branco.

## Como usar

No Swagger UI, onde estão todos os endpoints, siga esta ordem:

### 1. Cadastrar um tipo de combustível

```json
{
  "nome": "Diesel",
  "precoPorLitro": 8.00
}
```

### 2. Cadastrar uma bomba

`POST /bombasDeCombustivel`

```json
{
  "nome": "Bomba um",
  "tiposDeCombustivel": { "id": 1 }
}
```

### 3. Registrar um abastecimento

Informe a bomba e a quantidade de litros.

### 4. Consultar os abastecimentos

`GET /abastecimento`

```json
[
  {
    "id": 1,
    "bombasDeCombustivel": {
      "id": 1,
      "nome": "Bomba um",
      "tiposDeCombustivel": { "id": 1, "nome": "Diesel", "precoPorLitro": 8.00 }
    },
    "dataAbastecimento": "2026-12-29",
    "valorTotal": 400.00,
    "quantidadedeLitros": 50
  }
]
```

## Próximos passos

- Validação de dados
- Tratamento global de erros
- Suporte a litros fracionados com `BigDecimal`
- Testes unitários e de integração

## Autor

**Everton Holanda Lourenço da Silva** - [github.com/EvertonHLS13](https://github.com/EvertonHLS13)
