# Diagrama - Pedidos de restaurante

```mermaid
classDiagram
    class Comando {
        <<interface>>
        +executar()
    }

    class PedidoPratoComando {
        -cozinha: Cozinha
        -prato: String
        +executar()
    }

    class Cozinha {
        +preparar(prato: String)
    }

    class Garcom {
        -pedidos: List~Comando~
        +adicionarPedido(pedido: Comando)
        +enviarPedidosParaCozinha()
    }

    class Main {
        +main(args: String[])
    }

    Comando <|.. PedidoPratoComando
    PedidoPratoComando --> Cozinha
    Garcom o--> Comando
    Main ..> Cozinha : cria
    Main ..> Garcom : configura
    Main ..> PedidoPratoComando : adiciona
```
