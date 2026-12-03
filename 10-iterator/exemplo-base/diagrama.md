# Diagrama - Exemplo base Iterator

```mermaid
classDiagram
    class Iterador~T~ {
        <<interface>>
        +temProximo() boolean
        +proximo() T
    }

    class Colecao~T~ {
        <<interface>>
        +criarIterador() Iterador
    }

    class IteradorLista~T~ {
        -elementos: List
        -posicao: int
        +temProximo() boolean
        +proximo() T
    }

    class ListaNomes {
        -nomes: List
        +adicionar(nome: String)
        +criarIterador() Iterador
    }

    class Main {
        +main(args: String[])
    }

    Iterador <|.. IteradorLista
    Colecao <|.. ListaNomes
    ListaNomes ..> IteradorLista : cria
    Main ..> ListaNomes : percorre
    Main ..> Iterador : usa
```
