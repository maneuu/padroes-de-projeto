# Exercicio 02 - Observer: canal de noticias

Um canal publica uma noticia e todos os assinantes inscritos recebem a
informacao.

## Estrutura

- `Observador`: define como uma noticia sera recebida;
- `CanalNoticias`: assunto que mantem os assinantes;
- `Assinante`: observador concreto;
- `Main`: inscreve assinantes, publica noticias e cancela uma inscricao.

## Como executar

No PowerShell, dentro desta pasta:

```powershell
javac *.java
java Main
```

## Saida esperada

```text
Ana recebeu [Tecnologia]: Novo modelo de celular lancado
Bruno recebeu [Tecnologia]: Novo modelo de celular lancado
Ana recebeu [Esportes]: Time local vence o campeonato
```
