💰 API de Controle Financeiro com JWT
API REST desenvolvida com Spring Boot 4, Spring Security e JWT para controle financeiro com autenticação segura.

🚀 Tecnologias utilizadas
Java 21

Spring Boot

Spring Security

Spring Data JPA

Hibernate

H2 Database (memória)

JWT (Json Web Token)

Maven

🔐 Autenticação
A autenticação é feita via JWT.

📌 1️⃣ Login
POST /login

{
  "username": "guilherme",
  "password": "123456"
}
📌 2️⃣ Resposta
{
  "token": "seu_token_aqui"
}
📌 3️⃣ Usando o token
Nos endpoints protegidos, enviar no Header da requisição:

Authorization: Bearer SEU_TOKEN_AQUI
🗄 Banco de Dados
O projeto usa H2 em memória.

Console H2:
http://localhost:8081/h2-console
JDBC URL:

jdbc:h2:mem:finance-db
Usuário:

sa
Senha:

(vazio)
▶️ Como executar o projeto
mvn clean install
mvn spring-boot:run
Ou rodar pela sua IDE.

A aplicação sobe em:

http://localhost:8081
📂 Estrutura do Projeto
controller
service
repository
entity
security
🔐 Segurança
Autenticação via JWT

Filtro personalizado para validação do token

Senhas criptografadas

Endpoints protegidos via Spring Security

📌 Melhorias futuras
Controle de roles (ADMIN / USER)

Refresh Token

Deploy na nuvem

Banco persistente (PostgreSQL ou MySQL)

Testes automatizados

👨‍💻 Autor
Guilherme Marçal
