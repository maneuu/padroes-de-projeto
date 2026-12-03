# Observer

O Observer define uma dependencia entre um objeto **assunto** e varios
**observadores**. Quando o assunto muda, ele avisa os observadores registrados.

## Quando usar

- varios objetos precisam responder a uma mudanca de estado;
- o assunto nao deve depender de classes concretas;
- a quantidade de interessados pode variar durante a execucao;
- existe uma notificacao de eventos ou uma atualizacao de interface.

## Estrutura principal

- `Assunto`: registra, remove e notifica observadores;
- `Observador`: declara a operacao chamada pelo assunto;
- `AssuntoConcreto`: mantem o estado que interessa aos observadores;
- `ObservadorConcreto`: reage a cada notificacao.

## Consideracoes

- o registro e a remocao dos observadores sao dinamicos;
- evite regras de negocio dentro da interface de notificacao;
- tome cuidado com notificacoes em excesso;
- pode-se enviar o objeto alterado ou os dados necessarios como parametros.
