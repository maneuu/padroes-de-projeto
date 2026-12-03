# Exercicio 02 - Proxy: conta protegida

O proxy de protecao verifica se o usuario e o titular antes de permitir que a
consulta chegue ao servico real da conta.

## Estrutura

- `ServicoConta`: interface compartilhada pelo proxy e pela conta;
- `ContaBancaria`: objeto real que fornece o saldo;
- `ContaProxy`: verifica o titular e bloqueia acessos nao autorizados;
- `Main`: demonstra uma tentativa negada e uma consulta autorizada.

## Como executar

No PowerShell, dentro desta pasta:

```powershell
javac *.java
java Main
```

## Saida esperada

```text
Acesso negado para Carlos
Consultando saldo da conta
Saldo de Ana: R$ 1250,75
```
