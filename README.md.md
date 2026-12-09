# Brasil Platform

Plataforma digital para conexão entre anunciantes e clientes,
com recursos de anúncios, localização e agendamento.

## Estrutura do projeto

- backend: API REST desenvolvida em Java e Spring Boot.
- frontend: aplicação web desenvolvida com Next.js e TypeScript.
- infrastructure: configurações de infraestrutura e containers.
- documentation: documentação técnica e decisões arquiteturais.

## Tecnologias

### Backend

- Java 21
- Spring Boot 4.2
- Spring Security
- Spring Data JPA
- PostgreSQL
- Flyway

### Frontend

- Next.js
- React
- TypeScript

### Infraestrutura

- Docker
- Git

## Arquitetura

O projeto utiliza uma arquitetura de monólito modular no backend.

O Spring Boot será responsável pelas regras de negócio,
autenticação, autorização e acesso ao banco de dados.

O frontend consumirá as APIs REST disponibilizadas pelo backend.

## Execução

As instruções de instalação e execução serão documentadas
conforme a evolução do projeto.
