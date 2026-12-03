# Exercicio 01 - Command: controle de luzes

Um controle remoto executa um comando para ligar a luz e permite desfazer a
ultima acao.

## Estrutura

- `Comando`: declara execucao e reversao;
- `Luz`: receptor que liga e desliga a luz;
- `LigarLuzComando` e `DesligarLuzComando`: comandos concretos;
- `ControleRemoto`: invocador que executa e desfaz comandos;
- `Main`: conecta os objetos e demonstra ligar e desfazer.

## Como executar

No PowerShell, dentro desta pasta:

```powershell
javac *.java
java Main
```

## Saida esperada

```text
Luz da sala ligada
Luz da sala desligada
```
