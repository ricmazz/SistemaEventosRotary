# Sistema de Eventos Rotary

Sistema web para organizar treinamentos e eventos do Rotary, cobrindo divulgacao, inscricoes, pagamentos (quando aplicavel), listas de presenca e emissao de comprovantes/certificados. Oferece uma interface simples para os usuarios se inscreverem e acompanharem suas participacoes, alem de dashboards administrativos para que o Distrito gerencie vagas, credenciamentos e relatorios — reduzindo trabalho manual e acelerando o fluxo de atendimento durante os eventos.

## Stack
- Java + Spring Boot
- Thymeleaf (views)
- Flyway (migracoes)
- PostgreSQL (configurado via `application.properties`)

## Como executar
1) Configure o banco em `src/main/resources/application.properties` (este projeto usa PostgreSQL).
2) Garanta que o PostgreSQL esteja rodando e que o usuario/senha configurados estejam validos.
3) Rode as migracoes ao iniciar a aplicacao.
4) Inicie o servidor:

```bash
./mvnw spring-boot:run
```

A aplicacao sobe em `http://localhost:8080`.

## Exemplo de configuracao (sem dados reais)
```properties
spring.datasource.url=jdbc:postgresql://<host>:<porta>/<banco>
spring.datasource.username=<usuario>
spring.datasource.password=<senha>
spring.datasource.driver-class-name=org.postgresql.Driver
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=false
spring.flyway.enabled=true
```

## Principais fluxos
- **Publico**: acesso ao curso, formulario de inscricao, pagamento (quando habilitado) e comprovante.
- **Admin**: login, gestao de cursos, lista de inscritos e acompanhamento de status de pagamento.

## Endpoints principais (referencia)
- Publico
  - `GET /c/{slug}`: pagina do curso
  - `POST /c/{slug}/inscrever`: cria inscricao
  - `GET /c/{slug}/confirmacao/{id}`: comprovante/confirmacao
- Admin
  - `GET /admin`: painel
  - `GET /admin/courses`: lista de cursos
  - `GET /admin/courses/{id}/enrollments`: inscritos do curso

## Observacoes
- O layout das telas fica em `src/main/resources/templates`.
- Os estilos globais ficam em `src/main/resources/static/css/app.css`.

## Disclaimer
Este projeto foi desenvolvido com apoio de vibecode como parte de um processo de aprendizado em Java e tambem com o objetivo de melhorar a organizacao de eventos do Rotary/Rotaract/Interact. Ele pode evoluir conforme novas necessidades e feedback do Distrito e dos clubes.
