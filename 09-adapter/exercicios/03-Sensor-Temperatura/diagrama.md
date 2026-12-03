# Diagrama - Sensor de temperatura

```mermaid
classDiagram
    class SensorTemperatura {
        <<interface>>
        +lerTemperaturaCelsius() double
    }

    class SensorFahrenheitLegado {
        +lerTemperaturaFahrenheit() double
    }

    class SensorTemperaturaAdapter {
        -sensorLegado: SensorFahrenheitLegado
        +lerTemperaturaCelsius() double
    }

    class Main {
        +main(args: String[])
    }

    SensorTemperatura <|.. SensorTemperaturaAdapter
    SensorTemperaturaAdapter --> SensorFahrenheitLegado
    Main ..> SensorTemperatura : usa
    Main ..> SensorTemperaturaAdapter : cria
```
