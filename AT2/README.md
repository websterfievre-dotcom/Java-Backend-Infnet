# AT — Desenvolvimento de Serviços Web e Testes com Java

Dois projetos Maven: uma API REST em Java 21 com Javalin e testes JUnit, e um cliente Java com HttpURLConnection.

## Projetos
- **folha-pagamento-api**: servidor Javalin, Mensalista, Controller, Service, Repository e JUnit.
- **folha-pagamento-client**: clientes HTTP da Rubrica 3.

Requer JDK 21+ e Maven 3.9+. Compatível com o JDK 25 configurando o compilador para Java 21.

## Executar no IntelliJ
1. Abra **folha-pagamento-api/pom.xml** como projeto Maven e rode **br.edu.infnet.app.Main**. A API usa **localhost:7000**.
2. Execute os testes da classe **ApiTest**, ou, no terminal da API, execute **mvn clean test**.
3. Abra **folha-pagamento-client/pom.xml** como segundo projeto Maven.
4. Com a API ainda executando, rode **br.edu.infnet.client.Main** ou **mvn compile exec:java** no projeto cliente.

## Rubrica 1
- GET /hello — responde exatamente **Hello, Javalin!**.
- GET /status — JSON com **status: ok** e **timestamp** ISO-8601 atual.
- POST /echo — JSON com chave **mensagem**, devolvendo o mesmo JSON.
- GET /saudacao/{nome} — JSON com a mensagem **Olá, {nome}!**.

## Rubrica 4
- GET /mensalistas — lista todos os Mensalistas.
- GET /mensalistas/{matricula} — busca um Mensalista pela matrícula.
- POST /mensalistas — cria um Mensalista e retorna 201.

JSON de exemplo para POST /mensalistas:

```json
{"matricula":123,"nome":"Ana Souza","cargo":"Analista","tipo":"mensalista","salario":4200.00}
```

Validações: matrícula positiva e única; nome e cargo não vazios; salário positivo; tipo mensalista. Os erros retornam 400, 404 ou 409 conforme o caso.

**Persistência:** armazenamento em memória, reiniciado ao encerrar o servidor. As rubricas compartilhadas não exigem banco de dados, portanto não são necessárias credenciais Firebase.

## Rubrica 2
**ApiTest** testa os quatro requisitos obrigatórios: /hello (HTTP 200 e texto), POST Mensalista (HTTP 201), GET por matrícula após cadastro e GET de lista não vazia. Também testa /status, /echo, /saudacao, validação e erros.

## Rubrica 3
**ApiClient.java** usa **HttpURLConnection** e implementa POST Mensalista, GET lista, GET por matrícula e GET /status. **Main.java** demonstra as quatro chamadas e imprime as respostas.

## Entrega
Compacte os dois projetos Maven em **um ZIP**, removendo as pastas **target**. O professor **não aceita somente links externos** na entrega. O GitHub é usado para versionamento.

Este repositório contém código original desenvolvido para a atividade, não cópias do material didático ou credenciais do professor.