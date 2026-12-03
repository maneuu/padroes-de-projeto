# Diagrama - Exemplo base Adapter

```mermaid
classDiagram
    class TomadaBrasileira {
        <<interface>>
        +conectar()
    }

    class CarregadorEuropeu {
        +conectarPinoRedondo()
    }

    class AdaptadorTomada {
        -carregador: CarregadorEuropeu
        +conectar()
    }

    class Main {
        +main(args: String[])
    }

    TomadaBrasileira <|.. AdaptadorTomada
    AdaptadorTomada --> CarregadorEuropeu
    Main ..> TomadaBrasileira : usa
    Main ..> AdaptadorTomada : cria
```
