# Exercicio 03 - Iterator: cardapio vegetariano

O cardapio oferece um iterador que retorna somente os pratos vegetarianos,
sem exigir que o cliente filtre a lista completa.

## Estrutura

- `Iterador`: contrato comum de percurso;
- `Prato`: item do cardapio com indicador vegetariano;
- `Cardapio`: armazena pratos e cria o iterador filtrado;
- `IteradorVegetariano`: ignora pratos que nao atendem ao filtro;
- `Main`: percorre e exibe somente os pratos vegetarianos.

## Como executar

No PowerShell, dentro desta pasta:

```powershell
javac *.java
java Main
```

## Saida esperada

```text
Salada
Risoto de legumes
```
