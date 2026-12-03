# Diagrama - Editor de texto

```mermaid
classDiagram
    class Comando {
        <<interface>>
        +executar()
        +desfazer()
    }

    class InserirTextoComando {
        -editor: EditorTexto
        -texto: String
        +executar()
        +desfazer()
    }

    class EditorTexto {
        -conteudo: StringBuilder
        +inserir(texto: String)
        +removerDoFinal(quantidade: int)
        +getConteudo() String
    }

    class Historico {
        -comandos: Deque~Comando~
        +executar(comando: Comando)
        +desfazer()
    }

    class Main {
        +main(args: String[])
    }

    Comando <|.. InserirTextoComando
    InserirTextoComando --> EditorTexto
    Historico o--> Comando
    Main ..> EditorTexto : cria
    Main ..> Historico : usa
    Main ..> InserirTextoComando : envia
```
