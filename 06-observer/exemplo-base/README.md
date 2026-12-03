# Exemplo base - Observer

Este exemplo mostra o fluxo mais simples do padrao Observer:

- o assunto possui uma lista de observadores;
- observadores podem ser registrados e removidos;
- uma notificacao percorre todos os observadores ativos.

## Como executar

No PowerShell, dentro desta pasta:

```powershell
javac *.java
java Main
```

## Saida esperada

```text
Observador A recebeu: Nova atualizacao
Observador B recebeu: Nova atualizacao
Observador B recebeu: Atualizacao seguinte
```
