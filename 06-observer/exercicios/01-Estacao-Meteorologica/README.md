# Exercicio 01 - Observer: estacao meteorologica

Uma estacao meteorologica informa automaticamente todos os dispositivos
registrados sempre que recebe uma nova temperatura e umidade.

## Estrutura

- `Observador`: operacao chamada pela estacao;
- `EstacaoMeteorologica`: assunto que mantem as medidas;
- `Painel` e `Aplicativo`: observadores concretos;
- `Main`: registra observadores, altera medidas e remove um deles.

## Como executar

No PowerShell, dentro desta pasta:

```powershell
javac *.java
java Main
```

## Saida esperada

```text
Painel: 27,5 C, umidade de 68,0%
Aplicativo: nova leitura de 27,5 C e 68,0%
Painel: 25,0 C, umidade de 72,0%
```
