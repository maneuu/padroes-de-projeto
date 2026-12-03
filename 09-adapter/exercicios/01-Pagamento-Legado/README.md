# Exercicio 01 - Adapter: pagamento legado

O cliente informa o valor em reais, enquanto o sistema legado recebe o valor
como um numero inteiro de centavos. O adaptador converte a unidade antes de
delegar o pagamento.

## Estrutura

- `ProcessadorPagamento`: interface esperada pelo cliente;
- `SistemaPagamentoLegado`: sistema existente que recebe centavos;
- `PagamentoAdapter`: converte reais em centavos e delega a chamada;
- `Main`: usa o sistema legado atraves da interface atual.

## Como executar

No PowerShell, dentro desta pasta:

```powershell
javac *.java
java Main
```

## Saida esperada

```text
Pagamento legado processado: 4250 centavos
```
