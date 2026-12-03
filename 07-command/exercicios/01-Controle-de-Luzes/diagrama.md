# Diagrama - Controle de luzes

```mermaid
classDiagram
    class Comando {
        <<interface>>
        +executar()
        +desfazer()
    }

    class LigarLuzComando {
        -luz: Luz
        +executar()
        +desfazer()
    }

    class DesligarLuzComando {
        -luz: Luz
        +executar()
        +desfazer()
    }

    class Luz {
        -comodo: String
        -ligada: boolean
        +ligar()
        +desligar()
    }

    class ControleRemoto {
        -ultimoComando: Comando
        +pressionar(comando: Comando)
        +desfazer()
    }

    class Main {
        +main(args: String[])
    }

    Comando <|.. LigarLuzComando
    Comando <|.. DesligarLuzComando
    LigarLuzComando --> Luz
    DesligarLuzComando --> Luz
    ControleRemoto o--> Comando
    Main ..> Luz : cria
    Main ..> LigarLuzComando : configura
    Main ..> ControleRemoto : aciona
```
