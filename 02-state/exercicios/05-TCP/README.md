# Exercicio 05 - State: conexao TCP

Este exemplo usa o padrao **State** para representar estados simplificados de
uma conexao TCP.

## Estados e transicoes

- `Fechada`: pode iniciar a escuta ou uma conexao.
- `Ouvindo`: aguarda e aceita uma conexao.
- `Estabelecida`: representa uma conexao ativa e pode ser fechada.

O fluxo principal e:

```text
Fechada -> Ouvindo -> Estabelecida -> Fechada
```

## Estrutura

- `EstadoTCP`: contrato dos estados da conexao.
- `ConexaoTCP`: contexto que mantem o estado atual e delega as operacoes.
- `Fechada`, `Ouvindo` e `Estabelecida`: estados concretos.
- `Main`: demonstra o fluxo da conexao.
- `diagrama.md`: diagrama UML da estrutura do padrao.

Este e um modelo didatico simplificado. O TCP real possui mais estados e
transicoes, como `SYN_SENT`, `SYN_RECEIVED`, `FIN_WAIT` e `TIME_WAIT`.

## Como executar

No PowerShell, dentro desta pasta:

```powershell
javac (Get-ChildItem -Filter *.java)
java Main
```

## Saida esperada

```text
Estado atual: Fechada
Servidor TCP iniciou a escuta.
Estado atual: Ouvindo
Conexao TCP aceita.
Estado atual: Estabelecida
Conexao TCP encerrada.
Estado atual: Fechada
```
