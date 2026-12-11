# TP6 — HTTP e REST com HttpURLConnection

Execute as classes main de tp6.exercicio01 a tp6.exercicio12 no IntelliJ. A classe HttpClient centraliza HttpURLConnection, BufferedReader, DataOutputStream, status, corpo e tratamento de erros HTTP.

| Exercício | Classe |
|---|---|
| 01 | ListarEntidades |
| 02 | ConsultarEntidade |
| 03 | EntidadeInexistente |
| 04 | ParametrosUrl |
| 05 | CriarEntidade |
| 06 | ConsultarEntidadeCriada |
| 07 | AtualizarComPost |
| 08 | AtualizarComPut |
| 09 | ExcluirEntidade |
| 10 | ExclusaoInvalida |
| 11 | ConsultarOptions |
| 12 | SimpleApiCrud |

A API /sim/entities é stateless: POST, PUT e DELETE simulam operações, e GET posterior pode retornar dados fixos, não necessariamente refletindo a operação anterior. Observe os resultados reais. A Simple API usa ISBN gerado e tenta excluir apenas o item criado pelo exercício. A extração do ISBN pressupõe 13 dígitos consecutivos. As chamadas dependem de internet e disponibilidade do servidor. Compilação e respostas reais ainda não verificadas.
