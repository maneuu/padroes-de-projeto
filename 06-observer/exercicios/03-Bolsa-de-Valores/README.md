# Exercicio 03 - Observer: bolsa de valores

Cada investidor registrado recebe uma notificacao quando o valor de uma acao
e atualizado.

## Estrutura

- `Observador`: define a atualizacao recebida pelo investidor;
- `Acao`: assunto que possui o valor atual;
- `Investidor`: observador concreto;
- `Main`: registra investidores e altera o valor da acao.

## Como executar

No PowerShell, dentro desta pasta:

```powershell
javac *.java
java Main
```

## Saida esperada

```text
Maria: PETR4 agora vale R$ 40,20
Joao: PETR4 agora vale R$ 40,20
Joao: PETR4 agora vale R$ 39,75
```
