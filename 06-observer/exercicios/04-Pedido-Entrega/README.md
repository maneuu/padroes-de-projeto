# Exercicio 04 - Observer: pedido de entrega

Um pedido informa ao cliente e ao sistema de logistica sempre que seu status
e atualizado.

## Estrutura

- `ObservadorPedido`: define como o pedido sera informado;
- `Pedido`: assunto que controla o codigo e o status;
- `Cliente` e `SistemaLogistica`: observadores concretos;
- `Main`: registra observadores e simula as etapas da entrega.

## Como executar

No PowerShell, dentro desta pasta:

```powershell
javac *.java
java Main
```

## Saida esperada

```text
Lucas: pedido PED-100 agora esta Preparando
Logistica registrou PED-100 -> Preparando
Lucas: pedido PED-100 agora esta Em transporte
Logistica registrou PED-100 -> Em transporte
Lucas: pedido PED-100 agora esta Entregue
```
