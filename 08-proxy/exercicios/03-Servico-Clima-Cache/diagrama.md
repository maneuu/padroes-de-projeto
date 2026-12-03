# Diagrama - Servico de clima com cache

```mermaid
classDiagram
    class ServicoClima {
        <<interface>>
        +consultar(cidade: String) String
    }

    class ServicoClimaReal {
        +consultar(cidade: String) String
    }

    class ServicoClimaProxy {
        -servicoReal: ServicoClima
        -cache: Map~String, String~
        +consultar(cidade: String) String
    }

    class Main {
        +main(args: String[])
    }

    ServicoClima <|.. ServicoClimaReal
    ServicoClima <|.. ServicoClimaProxy
    ServicoClimaProxy --> ServicoClima : delega e armazena
    Main ..> ServicoClima : usa
    Main ..> ServicoClimaProxy : cria
```
