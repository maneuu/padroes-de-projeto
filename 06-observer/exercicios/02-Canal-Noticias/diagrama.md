# Diagrama - Canal de noticias

```mermaid
classDiagram
    class Observador {
        <<interface>>
        +receberNoticia(tema: String, noticia: String)
    }

    class CanalNoticias {
        +inscrever(observador: Observador)
        +cancelar(observador: Observador)
        +publicar(tema: String, noticia: String)
    }

    class Assinante {
        -nome: String
    }

    Observador <|.. Assinante
    CanalNoticias o--> Observador
```
