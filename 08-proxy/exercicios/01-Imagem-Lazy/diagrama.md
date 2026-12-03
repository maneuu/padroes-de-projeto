# Diagrama - Imagem sob demanda

```mermaid
classDiagram
    class Imagem {
        <<interface>>
        +exibir()
    }

    class ImagemReal {
        -arquivo: String
        +exibir()
    }

    class ImagemProxy {
        -arquivo: String
        -imagemReal: ImagemReal
        +exibir()
    }

    class Main {
        +main(args: String[])
    }

    Imagem <|.. ImagemReal
    Imagem <|.. ImagemProxy
    ImagemProxy --> ImagemReal
    Main ..> Imagem : usa
    Main ..> ImagemProxy : cria
```
