# Exercicio 03 - Proxy: servico de clima com cache

O proxy de cache guarda o resultado de uma consulta e reutiliza esse valor
quando a mesma cidade e consultada novamente.

## Estrutura

- `ServicoClima`: interface do servico de consulta;
- `ServicoClimaReal`: simula a consulta ao servico externo;
- `ServicoClimaProxy`: armazena resultados por cidade;
- `Main`: consulta duas vezes a mesma cidade para demonstrar o cache.

## Como executar

No PowerShell, dentro desta pasta:

```powershell
javac *.java
java Main
```

## Saida esperada

```text
Consultando servico externo para Recife
Clima: 24 C
Usando resultado em cache para Recife
Clima: 24 C
```
