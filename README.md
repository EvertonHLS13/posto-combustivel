#  Posto de Combustível API

API REST para gerenciar um posto de combustível: cadastro de tipos de combustível, bombas e registro de abastecimentos.

## Sobre o desafio

Projeto desenvolvido por Everton Holanda Lourenço da Silva como desafio Java Jr. Nesta versão, os controllers trabalham diretamente com as entidades, sem DTOs.

## Funcionalidades

- Gerenciamento de tipos de combustível e preço por litro
- Gerenciamento de bombas, cada uma vinculada a um tipo de combustível
- Registro de abastecimentos com cálculo do valor total (`preço por litro × litros`)
- Consulta dos abastecimentos realizados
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
    ├── entities      # Entidades JPA
    └── repository    # Repositórios Spring Data
```

## Como executar

Pré-requisito: JDK 21.

```bash
git clone https://github.com/EvertonHLS13/posto-combustivel.git
cd posto-combustivel
./mvnw spring-boot:run
```

| Recurso | Endereço |
|---|---|
| Swagger UI | http://localhost:8080/swagger-ui.html |
| OpenAPI (JSON) | http://localhost:8080/v3/api-docs |
| Console H2 | http://localhost:8080/h2-console |

Acesso ao H2: URL `jdbc:h2:file:./data/posto_combustivel_db`, usuário `sa`, senha em branco.

## Como usar

No Swagger UI, siga esta ordem:

1. Cadastre um tipo de combustível:

```json
{ "nome": "Diesel", "precoPorLitro": 8.00 }
```

2. Cadastre uma bomba (`POST /bombasDeCombustivel`):

```json
{ "nome": "Bomba um", "tiposDeCombustivel": { "id": 1 } }
```

3. Registre um abastecimento, informando a bomba e os litros.

4. Consulte o histórico em `GET /abastecimento`.

## Próximos passos

- DTOs de entrada e saída
- Validação de dados e tratamento global de erros
- Litros fracionados com `BigDecimal`
- Testes unitários e de integração

## Autor

**Everton Holanda Lourenço da Silva** - [github.com/EvertonHLS13](https://github.com/EvertonHLS13)
