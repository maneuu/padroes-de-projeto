# Exercicio 02 - Adapter: reprodutor de midia

O cliente usa uma interface generica de reproducao, enquanto o player legado
oferece um metodo especifico para videos. O adaptador traduz a chamada.

## Estrutura

- `ReprodutorMultimidia`: interface usada pelo cliente;
- `PlayerLegadoVideo`: player com uma interface especifica;
- `VideoAdapter`: adapta a interface generica ao metodo legado;
- `Main`: reproduz um video usando a interface do cliente.

## Como executar

No PowerShell, dentro desta pasta:

```powershell
javac *.java
java Main
```

## Saida esperada

```text
Reproduzindo video legado: aula.mp4
```
