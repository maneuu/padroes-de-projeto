# Diagrama - Exemplo base Proxy

```mermaid
classDiagram
    class Servico {
        <<interface>>
        +executar()
    }

    class ServicoReal {
        +executar()
    }

    class ServicoProxy {
        -servicoReal: ServicoReal
        +executar()
    }

    class Main {
        +main(args: String[])
    }

    Servico <|.. ServicoReal
    Servico <|.. ServicoProxy
    ServicoProxy --> ServicoReal
    Main ..> Servico : usa
    Main ..> ServicoProxy : cria
```
