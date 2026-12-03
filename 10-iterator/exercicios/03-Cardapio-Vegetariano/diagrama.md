# Diagrama - Cardapio vegetariano

```mermaid
classDiagram
    class Iterador~T~ {
        <<interface>>
        +temProximo() boolean
        +proximo() T
    }

    class Prato {
        -nome: String
        -vegetariano: boolean
        +getNome() String
        +isVegetariano() boolean
    }

    class Cardapio {
        -pratos: List~Prato~
        +adicionar(prato: Prato)
        +criarIteradorVegetariano() Iterador
    }

    class IteradorVegetariano {
        -pratos: List~Prato~
        -indice: int
        -proximo: Prato
        +temProximo() boolean
        +proximo() Prato
    }

    class Main {
        +main(args: String[])
    }

    Iterador <|.. IteradorVegetariano
    Cardapio o--> Prato
    Cardapio ..> IteradorVegetariano : cria
    Main ..> Cardapio : monta
    Main ..> Iterador : percorre
```
