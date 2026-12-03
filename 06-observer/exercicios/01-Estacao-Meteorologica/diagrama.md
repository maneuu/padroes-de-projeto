# Diagrama - Estacao meteorologica

```mermaid
classDiagram
    class Observador {
        <<interface>>
        +atualizar(temperatura: float, umidade: float)
    }

    class EstacaoMeteorologica {
        -temperatura: float
        -umidade: float
        +registrar(observador: Observador)
        +remover(observador: Observador)
        +alterarMedidas(temperatura: float, umidade: float)
    }

    class Painel
    class Aplicativo

    Observador <|.. Painel
    Observador <|.. Aplicativo
    EstacaoMeteorologica o--> Observador
```
