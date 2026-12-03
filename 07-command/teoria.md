# Command

O padrao **Command** encapsula uma solicitacao como um objeto. Assim, quem
solicita uma acao nao precisa conhecer diretamente o objeto que a executa.

## Quando usar

- separar quem dispara uma acao de quem a realiza;
- armazenar, enfileirar ou agendar solicitacoes;
- implementar historico e desfazer operacoes;
- escolher comandos em tempo de execucao.

## Estrutura principal

- `Comando`: declara a operacao de execucao;
- `ComandoConcreto`: guarda os dados necessarios e chama o receptor;
- `Receptor`: sabe realizar o trabalho;
- `Invocador`: dispara o comando sem conhecer os detalhes do receptor;
- `Main`: cria os objetos, conecta o comando ao receptor e inicia o fluxo.

## Consideracoes

- cada comando deve representar uma acao clara;
- comandos podem implementar `desfazer` quando a operacao puder ser revertida;
- filas de comandos permitem adiar ou agrupar a execucao;
- evite criar comandos sem necessidade quando uma chamada direta for suficiente.
