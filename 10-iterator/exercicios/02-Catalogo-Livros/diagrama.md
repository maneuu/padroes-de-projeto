# Diagrama - Catalogo de livros

```mermaid
classDiagram
    class Iterador~T~ {
        <<interface>>
        +temProximo() boolean
        +proximo() T
    }

    class Livro {
        -titulo: String
        +getTitulo() String
    }

    class CatalogoLivros {
        -livros: List~Livro~
        +adicionar(livro: Livro)
        +criarIteradorReverso() Iterador
    }

    class IteradorReversoLivros {
        -livros: List~Livro~
        -indice: int
        +temProximo() boolean
        +proximo() Livro
    }

    class Main {
        +main(args: String[])
    }

    Iterador <|.. IteradorReversoLivros
    CatalogoLivros o--> Livro
    CatalogoLivros ..> IteradorReversoLivros : cria
    Main ..> CatalogoLivros : monta
    Main ..> Iterador : percorre
```
