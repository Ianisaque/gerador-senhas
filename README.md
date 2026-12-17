# Gerador de Senhas

Aplicação web que gera senhas aleatórias usando Java e Spring Boot.
Meu primeiro projeto em Java.

![Tela do Gerador de Senhas](tela.png)

## Funcionalidades
- Tamanho de 4 a 32 caracteres
- Maiúsculas, minúsculas, números e símbolos
- Sorteio com SecureRandom

## Tecnologias
Java 17, Spring Boot 3.2.5, Maven, HTML, CSS e JavaScript

## Como executar
Requisitos: JDK 17+ e Maven.


```bash
mvn spring-boot:run
```

Depois, acesse http://localhost:8080

## API
`GET /api/senha?tamanho=12&simbolos=true`
