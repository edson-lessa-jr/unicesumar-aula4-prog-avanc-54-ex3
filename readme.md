# Exemplo 3: JSF Basic Components + H2 Database

Este projeto é um exemplo didático para a disciplina de Programação Avançada, demonstrando um CRUD (Cadastro e Listagem) simples usando JavaServer Faces (JSF) 2.3 e um banco de dados em memória (H2).

* **Autor:** Prof. Edson Orivaldo Lessa Junior
* **Disciplina:** Programação Avançada (Java)
* **Ciclo:** 54
* **Universidade:** Unicesumar

## 1\. Objetivo

O objetivo deste projeto é introduzir os componentes básicos de formulário e listagem do JSF, conectando-os a um backend Java que persiste dados em um banco H2.

O aluno aprenderá a:

* Configurar um projeto web Java com Maven (WAR).
* Utilizar componentes JSF como `<h:form>`, `<h:inputText>`, `<h:selectBooleanCheckbox>`, `<h:commandButton>` e `<h:dataTable>`.
* Conectar a interface (XHTML) com o backend (Java) usando *Expression Language* (EL) `#{...}`.
* Criar um *Managed Bean* (`@ManagedBean`) para controlar a tela.
* Utilizar escopos, como o `@ViewScoped`.
* Separar responsabilidades usando camadas: JSF Bean -\> Service -\> DAO.
* Conectar-se e realizar operações CRUD (Create, Read) em um banco de dados H2.
* Inicializar dados na aplicação usando um `ServletContextListener`.

## 2\. Tecnologias Utilizadas

* **Java 17:** Versão da linguagem.
* **JSF 2.3 (Mojarra):** Framework de componentes para a interface de usuário (View).
* **CDI (Weld):** Contexts and Dependency Injection, usado para gerenciar o ciclo de vida dos beans.
* **H2 Database (In-Memory):** Banco de dados leve que roda em memória. Ideal para testes e desenvolvimento, pois não requer instalação e é recriado a cada reinicialização da aplicação.
* **Maven:** Gerenciador de dependências e build do projeto.
* **Jetty Maven Plugin:** Servidor web embutido para rodar o projeto localmente.

## 3\. Estrutura do Projeto

Aqui está uma explicação das principais classes e arquivos:

### Camada de Visão (View)

* **`src/main/webapp/produtos.xhtml`**
    * É a nossa tela, escrita em XHTML (HTML com tags JSF).
    * Contém um `<h:form>` para o cadastro de novos produtos.
    * Os campos (`<h:inputText>`, `<h:selectBooleanCheckbox>`) são ligados aos atributos do `ProdutoBean` (ex: `value="#{produtoBean.nome}"`).
    * O botão "Salvar" (`<h:commandButton>`) chama um método no bean (ex: `action="#{produtoBean.salvar}"`).
    * A listagem é feita com `<h:dataTable>`, que itera sobre a `#{produtoBean.lista}`.

### Camada de Controle (Controller)

* **`src/main/java/br/com/exemplo/jsf/ProdutoBean.java`**
    * É o *Managed Bean* (o "cérebro" da tela).
    * `@ManagedBean(name = "produtoBean")`: Torna a classe acessível no XHTML como `#{produtoBean}`.
    * `@ViewScoped`: Define que este bean "vive" enquanto o usuário estiver na mesma tela. Se ele navegar para outra e voltar, um novo bean é criado.
    * Possui atributos (`nome`, `preco`, `promocao`) que guardam os dados do formulário.
    * Possui o método `salvar()`: é chamado pelo botão, usa o `ProdutoService` para persistir os dados e depois limpa os campos e recarrega a lista.
    * Possui o método `carregar()`: busca os dados do serviço e os coloca na `lista` (que é usada pelo `h:dataTable`).

### Camada de Negócio (Service)

* **`src/main/java/br/com/exemplo/service/ProdutoService.java`**
    * Faz a "ponte" entre o Bean (JSF) e o DAO (Banco de Dados).
    * No `salvar()`, ele converte o `preco` (que vem como String do formulário) para `BigDecimal` antes de enviar ao DAO.
    * No `listarDTO()`, ele busca a lista de `Produto` (entidade) do DAO e a converte para `ProdutoDTO`.
    * **Ponto didático (DTO):** Note que o `ProdutoDTO` (Data Transfer Object) é usado para transportar dados formatados para a tela. O serviço formata o `BigDecimal` (ex: 12.90) para uma String em Reais (ex: "R$ 12,90"), que é exibida na tabela. A tela não deve se preocupar com formatação.

### Camada de Dados (DAO)

* **`src/main/java/br/com/exemplo/dao/ProdutoDAO.java`**

    * DAO (Data Access Object). É a única classe que "sabe" falar com o banco de dados.
    * `criarTabelaSeNaoExistir()`: Executa o SQL `CREATE TABLE IF NOT EXISTS...`.
    * `inserir(Produto p)`: Usa `PreparedStatement` (a forma correta e segura) para inserir um produto.
    * `listarTodos()`: Executa um `SELECT`, percorre o `ResultSet` e transforma cada linha em um objeto `Produto`.

* **`src/main/java/br/com/exemplo/dao/Database.java`**

    * Classe utilitária que fornece a conexão JDBC com o banco H2.
    * URL: `jdbc:h2:mem:loja`: Define um banco em memória (`mem`) chamado `loja`.
    * `DB_CLOSE_DELAY=-1`: Impede que o H2 feche o banco enquanto houver conexões ativas (essencial para o modo em memória).

### Configuração e Inicialização

* **`src/main/java/br/com/exemplo/config/AppInitializer.java`**

    * Um `ServletContextListener` que roda *automaticamente* quando a aplicação web inicia (antes de qualquer usuário acessá-la).
    * No método `contextInitialized()`, ele chama o `ProdutoDAO` para criar a tabela e inserir dois produtos ("Café" e "Chocolate") como dados iniciais.

* **`pom.xml`**

    * Define todas as "peças" (dependências) que o projeto precisa (JSF, H2, Weld, etc.).
    * Configura o plugin do Jetty para rodar a aplicação na porta 8080 e no contexto `/app`.

* **`src/main/webapp/WEB-INF/web.xml`**

    * Configura o "coração" do JSF, o `Faces Servlet`.
    * Mapeia o servlet para que ele controle todas as requisições que terminam em `.xhtml`.
    * Inicializa o Weld (CDI).

## 4\. Fluxo da Aplicação (Passo a Passo)

1.  **Ao Iniciar (mvn jetty:run):**

    1.  O Jetty (servidor) sobe a aplicação.
    2.  O `AppInitializer` é acionado (`contextInitialized`).
    3.  A tabela `produto` é criada no H2.
    4.  "Café" e "Chocolate" são inseridos no banco.

2.  **Ao Acessar `produtos.xhtml`:**

    1.  O JSF cria uma instância do `ProdutoBean` (por causa do `@ViewScoped`).
    2.  O método `@PostConstruct init()` do `ProdutoBean` é chamado.
    3.  `init()` chama `carregar()`.
    4.  `carregar()` chama `service.listarDTO()`.
    5.  O serviço chama `dao.listarTodos()`, que busca "Café" e "Chocolate" do H2.
    6.  O serviço formata os preços (para "R$ 12,90" e "R$ 7,50") e retorna a lista de DTOs.
    7.  O `h:dataTable` no XHTML usa essa lista para renderizar a tabela HTML.

3.  **Ao Salvar um Novo Produto:**

    1.  O usuário preenche "Leite", "4.50" e marca "Promoção".
    2.  Clica em "Salvar".
    3.  O JSF atualiza os valores `nome`, `preco` e `promocao` dentro do `ProdutoBean`.
    4.  O JSF chama o método `action="#{produtoBean.salvar}"`.
    5.  O `salvar()` chama `service.salvar("Leite", "4.50", true)`.
    6.  O serviço converte "4.50" para `BigDecimal` e chama `dao.inserir(...)`.
    7.  O DAO salva o "Leite" no H2.
    8.  O método `salvar()` limpa os campos do bean (que limpa os campos do formulário na tela).
    9.  O método `salvar()` chama `carregar()` novamente.
    10. A lista é buscada do H2 (agora com 3 produtos) e a tabela na tela é atualizada.

## 5\. Como Executar

1.  **Pré-requisitos:**

    * JDK 17 (ou superior) instalado.
    * Apache Maven instalado.

2.  **Execução:**

    * Abra um terminal na pasta raiz do projeto (onde está o `pom.xml`).
    * Execute o comando:
      ```bash
      mvn jetty:run
      ```
    * O Maven baixará as dependências e iniciará o servidor Jetty.

3.  **Acesso:**

    * Abra seu navegador e acesse:
      [http://localhost:8080/app/produtos.xhtml](http://localhost:8080/app/)