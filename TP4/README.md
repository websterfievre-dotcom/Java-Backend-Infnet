# TP4 — Testes unitários com JUnit 5

## 1 — Ambiente
Abra o pom.xml da raiz no IntelliJ, sincronize Maven e configure JDK 21 ou superior. A dependência JUnit Jupiter e o Surefire estão no pom. Capture um print da configuração real.

## 2 — Primeiro teste
Execute testAddition em ScientificCalculatorTest. Espera-se um teste aprovado. O ícone verde indica sucesso, vermelho indica falha e o painel mostra quantidade e duração. Capture o print após executar.

## 3 — Quatro fases
testSubtract contém comentários de setup, execution, assertion e teardown. Não há recursos externos a liberar.

## 4 — Fixture
@BeforeEach cria uma nova calculadora antes de cada teste. O campo calculator é reutilizado no código, não a mesma instância entre testes, garantindo isolamento.

## 5–8 — Cenários
testSquareRootPositive, testSquareRootNegative, testDivideByZero, testLogPositiveNumbers e testSinCommonAngles cobrem os cenários solicitados. DELTA é a tolerância para comparação de doubles.

## 9 — Cobertura e comportamento
Priorize divide, squareRoot e log por terem caminhos normais e excepcionais. Teste zero e negativos conforme o domínio de cada função. Seno e cosseno exigem atenção à conversão de graus e à precisão. A cobertura de linhas e ramificações ajuda a encontrar caminhos não executados, mas não garante correção. Use Run with Coverage no IntelliJ para medir; nenhum percentual foi medido ainda.

## 10 — Nomes
testSquareRootNegative explicita a operação e a entrada inválida; testDivideByZero identifica a condição excepcional. Os nomes exigidos foram preservados. Os testes adicionais também descrevem seus cenários.

## 11 — Organização
ScientificCalculatorTest agrupa operações aritméticas, funções científicas, trigonometria e erros por comentários.

## Execução
Na raiz do repositório: mvn test -Dtest=ScientificCalculatorTest
Ou execute a classe de testes no IntelliJ. São esperados 14 testes aprovados. Os prints devem ser obtidos na execução real.
