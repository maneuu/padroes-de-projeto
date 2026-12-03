# Diagrama - Bolsa de valores

```mermaid
classDiagram
    class Observador {
        <<interface>>
        +atualizar(codigo: String, valor: double)
    }

    class Acao {
        -codigo: String
        -valor: double
        +registrar(observador: Observador)
        +remover(observador: Observador)
        +alterarValor(novoValor: double)
    }

    class Investidor {
        -nome: String
    }

    Observador <|.. Investidor
    Acao o--> Observador
```
