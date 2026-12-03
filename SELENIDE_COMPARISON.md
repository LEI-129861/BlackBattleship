# Comparação da suite Selenium WebDriver com Selenide

## Documentação consultada

A documentação oficial descreve o Selenide como uma ferramenta de testes construída
por cima do Selenium WebDriver. A API central segue três passos: `open(url)`,
selecionar/interagir com `$` ou `$$` e verificar condições com `should*`. Essas
verificações aguardam automaticamente a condição (4 segundos por omissão); o browser
é gerido pelo Selenide e falhas podem gerar screenshots.

Referências: [API e guia do Selenide](https://selenide.org/documentation.html) e
[Selenide vs Selenium](https://selenide.org/documentation/selenide-vs-selenium.html).

## Implementação

A nova suite [SelenideUserStorySuiteTest.java](src/test/java/iscteiul/ista/blackbattleship/SelenideUserStorySuiteTest.java)
reproduz os dois percursos das suites Selenium [UserStoryTest1Test.java](UserStoryTest1Test.java)
e [UserStoryIstarTest.java](UserStoryIstarTest.java):

1. Abrir a página ISTAR, navegar para People, abrir José Reis e a aba
   «Ensino e Orientações».
2. Abrir o perfil de Joana Martinho e abrir «Produções Científicas e Citações».

O segundo percurso vai diretamente ao perfil de Joana no portal Ciência_Iscte porque
o seletor `#box-7` do teste original não existe na homepage atual. A suite também
rejeita o consentimento opcional de cookies quando o diálogo aparece. Acrescenta
verificações de URL, usa esperas automáticas e fecha o browser após cada teste. O modo
headless permite executar sem sessão gráfica. A dependência Selenide já existia no
[pom.xml](pom.xml).

## Comparação do código

| Aspeto | Selenium WebDriver | Selenide |
|---|---|---|
| Browser | Instancia e guarda `WebDriver`; chama `quit()` | `open()` e `closeWebDriver()`; sem campo `WebDriver` |
| Elementos | `driver.findElement(By...)` | `$` com `By` |
| Esperas | Nenhuma explícita na suite original | `shouldBe(clickable/visible)` aguarda a condição |
| Source set | As duas classes na raiz não são descobertas pelo Maven | Classe em `src/test/java`, descoberta pelo Surefire |
| Ciclo de vida | Cria e fecha um driver por teste | Abre e fecha o WebDriver gerido pelo Selenide |

Os testes Selenium originais têm 95 linhas físicas no total (47 + 48). A suite
Selenide tem **86 linhas físicas**: redução de **9 linhas (9%)**, apesar de incluir
asserções de navegação e tratamento do consentimento de cookies que não existem nos
testes originais. A contagem inclui linhas em branco e não mede diretamente esforço
ou robustez.

## Execução

```bash
mvn -Dtest=SelenideUserStorySuiteTest test
```

Resultado observado: **2 testes executados, 0 falhas, 0 erros** (Chrome headless,
Selenide 7.6.0). Os testes dependem dos websites ISTAR/Ciência_Iscte e de Google
Chrome instalado.

## Relatório Allure

O adaptador JUnit 5 grava os resultados em `target/allure-results`, conforme a
configuração no [pom.xml](pom.xml). A execução desta suite gerou um relatório Allure
2.30.0 em `target/site/allure-maven-plugin/index.html`.

Para repetir pelo Maven:

```bash
mvn clean -Dtest=SelenideUserStorySuiteTest test
mvn allure:report
```

Também é possível, no IntelliJ, clicar com o botão direito em `target/allure-results`
e escolher **Allure Report: Generate**; depois, no diretório criado, escolher
**Allure Report: Open Generated Report**. O plugin Allure TestOps Support usa o
caminho do executável Allure Report configurado em **Settings → Tools → Allure
TestOps**. Referência: [integração oficial com JetBrains IDEs](https://allurereport.org/docs/integrations-jetbrains/).
