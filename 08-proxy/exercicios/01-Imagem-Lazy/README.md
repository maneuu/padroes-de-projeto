# Exercicio 01 - Proxy: imagem sob demanda

O proxy virtual adia o carregamento de uma imagem ate que ela seja exibida.
Nas exibicoes seguintes, a mesma imagem carregada e reutilizada.

## Estrutura

- `Imagem`: interface comum ao proxy e ao objeto real;
- `ImagemReal`: carrega e exibe o arquivo;
- `ImagemProxy`: cria `ImagemReal` somente na primeira exibicao;
- `Main`: demonstra a criacao sob demanda e a reutilizacao.

## Como executar

No PowerShell, dentro desta pasta:

```powershell
javac *.java
java Main
```

## Saida esperada

```text
Proxy criado; imagem ainda nao carregada
Carregando imagem: paisagem.jpg
Exibindo imagem: paisagem.jpg
Exibindo imagem: paisagem.jpg
```
