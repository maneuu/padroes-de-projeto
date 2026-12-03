# Exercicio 02 - Iterator: catalogo de livros

O catalogo fornece um iterador que percorre os livros em ordem reversa de
insercao, sem revelar ao cliente a estrutura usada para armazena-los.

## Estrutura

- `Iterador`: contrato comum de percurso;
- `Livro`: elemento do catalogo;
- `CatalogoLivros`: guarda os livros e cria o iterador reverso;
- `IteradorReversoLivros`: percorre a lista do ultimo ao primeiro;
- `Main`: demonstra a ordem reversa.

## Como executar

No PowerShell, dentro desta pasta:

```powershell
javac *.java
java Main
```

## Saida esperada

```text
Ciencia
Historia
Aventura
```
