# Diagrama - Conta protegida

```mermaid
classDiagram
    class ServicoConta {
        <<interface>>
        +consultarSaldo(usuario: String) double
    }

    class ContaBancaria {
        -saldo: double
        +consultarSaldo(usuario: String) double
    }

    class ContaProxy {
        -titular: String
        -contaReal: ServicoConta
        +consultarSaldo(usuario: String) double
    }

    class Main {
        +main(args: String[])
    }

    ServicoConta <|.. ContaBancaria
    ServicoConta <|.. ContaProxy
    ContaProxy --> ServicoConta : protege
    Main ..> ServicoConta : usa
    Main ..> ContaProxy : cria
```
