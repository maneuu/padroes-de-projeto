# Proxy

O padrao **Proxy** fornece um substituto para outro objeto e controla o acesso
a ele. O proxy implementa a mesma interface do objeto real, permitindo
adicionar controle sem mudar quem o utiliza.

## Quando usar

- adiar a criacao de um objeto pesado (proxy virtual);
- verificar permissoes antes de acessar um recurso (proxy de protecao);
- armazenar resultados para evitar chamadas repetidas (proxy de cache);
- controlar o acesso a um servico remoto.

## Estrutura principal

- `Servico`: interface compartilhada pelo proxy e pelo objeto real;
- `ServicoReal`: objeto que executa o trabalho principal;
- `Proxy`: implementa a mesma interface e controla o acesso ao objeto real;
- `Main`: monta os objetos e usa o servico atraves da interface.

## Consideracoes

- o cliente deve poder usar o proxy no lugar do objeto real;
- o proxy deve manter o mesmo contrato do servico;
- nao confunda Proxy, que controla acesso, com Decorator, que acrescenta
  responsabilidades ao objeto.
