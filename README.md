# Sistema de Monitoramento de Temperatura com Server-Sent Events (SSE)

## Descrição

Este projeto foi desenvolvido utilizando **Java**, **Spring Boot** e **Server-Sent Events (SSE)** para simular o monitoramento de sensores de temperatura em tempo real.

A aplicação gera automaticamente leituras para três sensores:

* Sala
* Server
* Externo

As informações são enviadas continuamente pelo servidor para uma página HTML, que atualiza os valores automaticamente sem necessidade de recarregar a página.

---

## Tecnologias Utilizadas

* Java 17
* Spring Boot 3
* Spring Web
* Server-Sent Events (SSE)
* HTML5
* CSS3
* JavaScript
* Maven

---

## Estrutura do Projeto

```
src
├── main
│   ├── java
│   │   └── br.com.puc.ssetemperatura
│   │       ├── config
│   │       ├── controller
│   │       ├── model
│   │       ├── service
│   │       ├── simulator
│   │       └── SseTemperaturaApplication.java
│   │
│   └── resources
│       ├── static
│       │   └── index.html
│       └── application.properties
```

---

## Como executar

1. Abrir o projeto no IntelliJ IDEA.

2. Certificar-se de que o Java 17 está configurado.

3. Aguardar o Maven baixar todas as dependências.

4. Executar a classe:

```
SseTemperaturaApplication.java
```

5. Abrir o navegador e acessar:

```
http://localhost:8080
```

---

## Endpoint SSE

A aplicação disponibiliza o seguinte endpoint para transmissão dos eventos:

```
GET /sensores/stream
```

Esse endpoint utiliza o protocolo **Server-Sent Events (SSE)** e envia continuamente as leituras dos sensores conectados.

---

## Funcionalidades

* Simulação automática de sensores de temperatura.
* Atualização em tempo real utilizando Server-Sent Events.
* Comunicação unidirecional entre servidor e cliente.
* Exibição das temperaturas em cards.
* Atualização automática sem recarregar a página.
* Indicação do estado da conexão.

---

## Autor

Projeto desenvolvido como atividade acadêmica da disciplina **Mensageria e Streams em Aplicações**.

## Demonstração

### Tela 1
![Tela 1](screenshot1.png)

### Tela 2
![Tela 2](screenshot2.png)

### Tela 3
![Tela 3](screenshot3.png)