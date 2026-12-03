# Adapter

O padrao **Adapter** converte a interface de uma classe em outra interface
esperada pelo cliente. Ele permite que classes com contratos incompatíveis
trabalhem juntas sem alterar o codigo existente.

## Quando usar

- integrar uma biblioteca ou sistema legado;
- converter formatos ou unidades entre interfaces;
- reaproveitar uma classe que nao oferece a interface exigida pelo cliente.

## Estrutura principal

- `Alvo`: interface que o cliente espera;
- `Adaptado`: classe existente com uma interface diferente;
- `Adapter`: implementa o alvo e traduz as chamadas para o adaptado;
- `Main`: conecta o cliente ao adaptador e demonstra a integracao.

## Consideracoes

- prefira composicao: o adaptador recebe o objeto adaptado;
- mantenha no adaptador somente as conversoes necessarias;
- nao confunda Adapter, que converte interfaces, com Proxy, que controla
  acesso, ou Decorator, que acrescenta responsabilidades.
