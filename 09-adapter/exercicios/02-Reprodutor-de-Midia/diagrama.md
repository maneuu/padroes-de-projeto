# Diagrama - Reprodutor de midia

```mermaid
classDiagram
    class ReprodutorMultimidia {
        <<interface>>
        +reproduzir(arquivo: String)
    }

    class PlayerLegadoVideo {
        +reproduzirVideo(arquivo: String)
    }

    class VideoAdapter {
        -player: PlayerLegadoVideo
        +reproduzir(arquivo: String)
    }

    class Main {
        +main(args: String[])
    }

    ReprodutorMultimidia <|.. VideoAdapter
    VideoAdapter --> PlayerLegadoVideo
    Main ..> ReprodutorMultimidia : usa
    Main ..> VideoAdapter : cria
```
