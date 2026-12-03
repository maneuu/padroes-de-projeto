# Diagrama - Pagamento legado

```mermaid
classDiagram
    class ProcessadorPagamento {
        <<interface>>
        +pagar(valorEmReais: double)
    }

    class SistemaPagamentoLegado {
        +processarPagamentoEmCentavos(valorEmCentavos: long)
    }

    class PagamentoAdapter {
        -sistemaLegado: SistemaPagamentoLegado
        +pagar(valorEmReais: double)
    }

    class Main {
        +main(args: String[])
    }

    ProcessadorPagamento <|.. PagamentoAdapter
    PagamentoAdapter --> SistemaPagamentoLegado
    Main ..> ProcessadorPagamento : usa
    Main ..> PagamentoAdapter : cria
```
