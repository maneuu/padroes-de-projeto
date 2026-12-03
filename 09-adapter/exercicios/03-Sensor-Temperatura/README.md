# Exercicio 03 - Adapter: sensor de temperatura

O sistema espera a temperatura em Celsius, mas o sensor legado fornece o valor
em Fahrenheit. O adaptador converte a unidade antes de retornar a leitura.

## Estrutura

- `SensorTemperatura`: interface esperada pelo sistema;
- `SensorFahrenheitLegado`: sensor existente que retorna Fahrenheit;
- `SensorTemperaturaAdapter`: converte Fahrenheit para Celsius;
- `Main`: consulta o sensor atraves da interface esperada.

## Como executar

No PowerShell, dentro desta pasta:

```powershell
javac *.java
java Main
```

## Saida esperada

```text
Temperatura: 25,0 C
```
