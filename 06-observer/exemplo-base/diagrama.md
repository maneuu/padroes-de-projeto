# Diagrama - Observer

```mermaid
classDiagram
    class Observador {
        <<interface>>
        +atualizar(mensagem: String)
    }

    class Assunto {
        -observadores: List~Observador~
        +registrar(observador: Observador)
        +remover(observador: Observador)
        +notificar(mensagem: String)
    }

    class ObservadorConcretoA
    class ObservadorConcretoB

    Observador <|.. ObservadorConcretoA
    Observador <|.. ObservadorConcretoB
    Assunto o--> Observador
```
