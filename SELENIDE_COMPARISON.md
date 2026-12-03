# Comparação das suites Selenium WebDriver e Selenide

## Documentação consultada

A documentação oficial descreve Selenide como uma ferramenta de automação baseada
no Selenium WebDriver. A API simplifica a interação com a página (`open`, `$`, `$$`)
e as verificações com `should*` aguardam automaticamente as condições. O Selenide
também gere o ciclo de vida do WebDriver e integra-se com o Allure.

Referências: [documentação Selenide](https://selenide.org/documentation.html) e
[Selenide vs Selenium](https://selenide.org/documentation/selenide-vs-selenium.html).

## Cobertura

Os três ficheiros Selenium IDE do projeto definem 12 histórias: `TestSuite_125321.side`,
`TestSuite_129861.side` e `TestSuite_129886.side`. A implementação Selenide cobre-as
em duas classes:

| História | Verificação Selenide |
|---|---|
| US-06 | Inicia um jogo contra o robô e mostra os dois tabuleiros |
| US-07 | Mostra os modos de jogo |
| US-10 | Dispara na primeira célula do tabuleiro adversário |
| US-24 | Mostra o ranking de 30 dias |
| US-31 | Mostra as quatro categorias da loja |
| US-34 | Mostra os preços mensal e anual do Plus |
| US-36 | Apresenta a interface em ecrã de telemóvel |
| US-37 | Mostra as ligações para as aplicações móveis |
| US-38 | Mostra as secções de regras, armas e estratégia |
| US-39 | Confirma a disponibilidade do Português no menu de idioma |
| US-41 | Mostra as ligações de privacidade e termos |
| US-42 | Confirma os metadados de partilha |

As oito histórias adicionais estão em
[SelenideUserStorySuiteTest.java](src/test/java/iscteiul/ista/blackbattleship/SelenideUserStorySuiteTest.java);
US-07, US-36, US-37 e US-41 estão em
[BattleshipModeTest.java](src/test/java/iscteiul/ista/blackbattleship/selenide/BattleshipModeTest.java).
Foram também preservados os dois percursos ISTAR da suite Selenide inicial em
[SelenideIstarSuiteTest.java](src/test/java/iscteiul/ista/blackbattleship/SelenideIstarSuiteTest.java).
Os três testes da demonstração JetBrains também foram convertidos em
[SelenideMainPageTest.java](src/test/java/iscteiul/ista/blackbattleship/SelenideMainPageTest.java).
Assim, a cobertura Selenide completa inclui 17 testes: 12 histórias Selenium IDE,
dois percursos ISTAR e três testes JetBrains.

## Comparação do código

| Aspeto | Selenium WebDriver | Selenide |
|---|---|---|
| Abrir páginas | `driver.get(url)` | `open(url)` |
| Encontrar elementos | `driver.findElement(By...)` e `findElements` | `$` e `$$` |
| Esperas | `WebDriverWait` explícito ou esperas próprias | `shouldBe`/`shouldHave` aguardam a condição |
| Ciclo de vida | Criar e terminar o `WebDriver` em cada teste | WebDriver gerido pelo Selenide; `closeWebDriver()` no teardown |
| Falhas e relatórios | Tratamento manual de screenshots e resultados | `AllureSelenide` anexa screenshots e source da página |

Selenide reduz o código de infraestrutura e torna as condições esperadas mais legíveis,
mantendo a possibilidade de usar `By` e APIs Selenium quando necessário. A execução
também identificou e corrigiu uma declaração duplicada de `selenium-java` no
[pom.xml](pom.xml), que fazia o Maven ignorar a dependência de compilação já declarada.

## Executar a suite

```bash
mvn -Dtest=SelenideIstarSuiteTest,SelenideUserStorySuiteTest,BattleshipModeTest,SelenideMainPageTest test
```

Resultado validado: **17 testes executados, 0 falhas e 0 erros**, em Chrome headless.
Os testes exigem acesso aos serviços em `papergames.io`, ISTAR/Ciência_Iscte, JetBrains
e Chrome instalado.

## Relatório Allure

O adaptador Allure JUnit 5 e o adaptador Selenide estão declarados no
[pom.xml](pom.xml). Os resultados ficam em `target/allure-results`; o relatório HTML
é gerado em `target/site/allure-maven-plugin/index.html`.

```bash
mvn clean -Dtest=SelenideIstarSuiteTest,SelenideUserStorySuiteTest,BattleshipModeTest,SelenideMainPageTest test
mvn allure:report
```

No IntelliJ, também é possível gerar o relatório a partir de `target/allure-results`
com **Allure Report: Generate** e abri-lo com **Allure Report: Open Generated Report**.
Referência: [integração oficial com JetBrains IDEs](https://allurereport.org/docs/integrations-jetbrains/).
