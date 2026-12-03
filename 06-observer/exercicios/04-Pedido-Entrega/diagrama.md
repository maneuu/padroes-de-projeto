# Diagrama - Pedido de entrega

```mermaid
classDiagram
    class ObservadorPedido {
        <<interface>>
        +pedidoAtualizado(codigo: String, status: String)
    }

    class Pedido {
        -codigo: String
        -status: String
        +registrar(observador: ObservadorPedido)
        +remover(observador: ObservadorPedido)
        +alterarStatus(novoStatus: String)
    }

    class Cliente
    class SistemaLogistica

    ObservadorPedido <|.. Cliente
    ObservadorPedido <|.. SistemaLogistica
    Pedido o--> ObservadorPedido
```
