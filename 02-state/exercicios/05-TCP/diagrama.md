# Diagrama - State: conexao TCP

```mermaid
classDiagram
    class ConexaoTCP {
        -EstadoTCP estado
        +ConexaoTCP()
        +ouvir()
        +conectar()
        +fechar()
        +definirEstado(EstadoTCP estado)
    }

    class EstadoTCP {
        <<interface>>
        +ouvir(ConexaoTCP conexao)*
        +conectar(ConexaoTCP conexao)*
        +fechar(ConexaoTCP conexao)*
        +exibirStatus()*
    }

    class Fechada
    class Ouvindo
    class Estabelecida

    ConexaoTCP o--> EstadoTCP : estado atual
    EstadoTCP <|.. Fechada
    EstadoTCP <|.. Ouvindo
    EstadoTCP <|.. Estabelecida
```

## Fluxo de estados

```mermaid
stateDiagram-v2
    [*] --> Fechada
    Fechada --> Ouvindo : ouvir()
    Ouvindo --> Estabelecida : conectar()
    Estabelecida --> Fechada : fechar()
```
