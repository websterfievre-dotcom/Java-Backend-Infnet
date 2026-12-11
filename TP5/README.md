# TP5 — TDD e dublês de teste

Execute `mvn test -Dtest=CalculadoraReembolsoTest` na raiz ou execute a classe de testes no IntelliJ. São esperados 14 testes.

## Etapas
1. Reembolso de 200 com 70% = 140.
2. Casos de borda: zero e cobertura integral.
3. Calculadora isolada.
4. Paciente dummy, sem participação no cálculo.
5. HistoricoFake com lista em memória.
6. PlanoSaude stub com lambdas de 50% e 80%.
7. AuditoriaSpy registra chamadas e consulta.
8. Mock Mockito simula autorização; negativa lança IllegalStateException.
9. Helper criarConsulta reutilizado nos testes.
10. Helper comparar usa tolerância de 0.01.
11. Teto de 150, com testes abaixo, acima e exatamente no limite.
12. Integração de stub, mock, fake e spy.

O código representa o estado final das etapas, não uma demonstração executada do ciclo red-green-refactor. A autorização é exigida no método reembolsar; calcular apenas simula o valor. Testes ainda não executados.
