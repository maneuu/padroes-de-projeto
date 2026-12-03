# Diagrama - Exemplo base Command

```mermaid
classDiagram
    class Comando {
        <<interface>>
        +executar()
    }

    class LigarLuzComando {
        -luz: Luz
        +executar()
    }

    class Luz {
        +ligar()
    }

    class ControleRemoto {
        -comando: Comando
        +configurarComando(comando: Comando)
        +pressionarBotao()
    }

    class Main {
        +main(args: String[])
    }

    Comando <|.. LigarLuzComando
    LigarLuzComando --> Luz
    ControleRemoto o--> Comando
    Main ..> Luz : cria
    Main ..> LigarLuzComando : configura
    Main ..> ControleRemoto : aciona
```
