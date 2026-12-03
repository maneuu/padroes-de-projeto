# Exercicio 02 - Command: editor de texto

O editor encapsula cada insercao em um comando. O historico guarda os comandos
executados e permite desfazer a ultima insercao.

## Estrutura

- `Comando`: declara execucao e reversao;
- `EditorTexto`: receptor que altera o conteudo;
- `InserirTextoComando`: guarda o texto a inserir e sabe reverter a operacao;
- `Historico`: invocador e pilha de comandos executados;
- `Main`: insere texto e desfaz a ultima operacao.

## Como executar

No PowerShell, dentro desta pasta:

```powershell
javac *.java
java Main
```

## Saida esperada

```text
Texto: Ola mundo!
Apos desfazer: Ola 
```
