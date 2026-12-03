# Exercicio 01 - Iterator: playlist

Uma playlist fornece um iterador para percorrer as musicas em ordem, sem
expor sua lista interna ao cliente.

## Estrutura

- `Iterador`: contrato para percorrer elementos;
- `Musica`: elemento armazenado na playlist;
- `Playlist`: colecao que armazena musicas e cria o iterador;
- `IteradorPlaylist`: controla a posicao atual;
- `Main`: percorre a playlist e exibe cada musica.

## Como executar

No PowerShell, dentro desta pasta:

```powershell
javac *.java
java Main
```

## Saida esperada

```text
Tocando: Primeira musica
Tocando: Segunda musica
Tocando: Terceira musica
```
