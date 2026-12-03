# Diagrama - Playlist

```mermaid
classDiagram
    class Iterador~T~ {
        <<interface>>
        +temProximo() boolean
        +proximo() T
    }

    class Musica {
        -titulo: String
        +getTitulo() String
    }

    class Playlist {
        -musicas: List~Musica~
        +adicionar(musica: Musica)
        +criarIterador() Iterador
    }

    class IteradorPlaylist {
        -musicas: List~Musica~
        -indice: int
        +temProximo() boolean
        +proximo() Musica
    }

    class Main {
        +main(args: String[])
    }

    Iterador <|.. IteradorPlaylist
    Playlist o--> Musica
    Playlist ..> IteradorPlaylist : cria
    Main ..> Playlist : monta
    Main ..> Iterador : percorre
```
