# Exercicio 03 - Command: pedidos de restaurante

O garcom recebe pedidos como comandos e os envia em lote para a cozinha. A
cozinha executa cada pedido sem precisar conhecer o garcom.

## Estrutura

- `Comando`: contrato de execucao de um pedido;
- `PedidoPratoComando`: encapsula o prato e delega seu preparo;
- `Cozinha`: receptor que prepara os pratos;
- `Garcom`: invocador que armazena e envia a fila de pedidos;
- `Main`: monta os pedidos e os envia para a cozinha.

## Como executar

No PowerShell, dentro desta pasta:

```powershell
javac *.java
java Main
```

## Saida esperada

```text
Cozinha preparando: Pizza
Cozinha preparando: Hamburguer
```
