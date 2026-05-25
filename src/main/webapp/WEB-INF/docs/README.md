 Questão 3 — Arquitetura MVC
A arquitetura de uma aplicação Java Web utilizando Servlets e JSPs é baseada no modelo MVC (Model-View-Controller).
## Model
O Model é responsável pelos dados da aplicação e pelas regras de negócio. Ele realiza o processamento das informações e manipula os dados utilizados pela aplicação.
## View
A View é a parte visual da aplicação. Em aplicações Java Web, normalmente são utilizadas páginas JSP para mostrar informações ao usuário.
## Controller
O Controller é responsável por receber as requisições dos usuários, processar as informações e controlar o fluxo da aplicação. Os Servlets atuam como Controller.
## Funcionamento do MVC
O usuário envia uma requisição para o Controller. O Controller processa a requisição, utiliza o Model quando necessário e encaminha os dados para a View. A View gera a resposta que será exibida ao usuário.

 Questão 4 — Processamento de Requisições HTTP
O protocolo HTTP funciona no modelo requisição-resposta.
Quando o usuário acessa uma aplicação Web, o navegador envia uma requisição HTTP ao servidor. O Servlet recebe essa requisição e executa o processamento necessário.
Os Servlets podem trabalhar com diferentes tipos de requisições HTTP, como:
- `doGet()` para requisições GET
- `doPost()` para requisições POST
Após o processamento, o Servlet gera uma resposta HTTP e envia ao navegador do usuário.
## Ciclo de vida do Servlet
### init()
Executado apenas uma vez quando o Servlet é criado pelo servidor.
### service()
Responsável por atender as requisições recebidas.
### destroy()
Executado quando o Servlet é removido do servidor.
## Content-Type
O cabeçalho `Content-Type` informa ao navegador o tipo de conteúdo enviado na resposta.
Exemplo:
```java
response.setContentType("text/html");

Questão 5 — Arquivos Estáticos e Dinâmicos
a) Arquivos estáticos e dinâmicos
Arquivos estáticos são arquivos cujo conteúdo não muda automaticamente, como HTML, CSS e JavaScript.
Arquivos dinâmicos são gerados durante a execução da aplicação, como páginas JSP.

b) Pasta utilizada para arquivos estáticos
Normalmente os arquivos estáticos ficam armazenados na pasta:
webapp
Por padrão, os arquivos estáticos dentro dessa pasta podem ser acessados publicamente pelo navegador.

c) Pasta utilizada para arquivos JSP
Os arquivos JSP geralmente ficam armazenados na pasta:
WEB-INF
Quando os arquivos JSP ficam dentro da pasta WEB-INF, eles não podem ser acessados diretamente pelo navegador, aumentando a segurança da aplicação.
Nesse caso, o acesso deve ser realizado por meio de Servlets.
Declaração de Uso de IA
Foi utilizada ferramenta de Inteligência Artificial apenas como apoio aos estudos, organização das ideias e revisão do conteúdo, seguindo o código de conduta da disciplina.