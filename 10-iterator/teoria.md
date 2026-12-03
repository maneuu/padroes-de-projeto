# Iterator

O padrao **Iterator** fornece uma forma de percorrer os elementos de uma
colecao sem expor como essa colecao armazena seus dados.

## Quando usar

- percorrer uma colecao sem expor sua estrutura interna;
- oferecer diferentes formas de percorrer os mesmos elementos;
- separar a logica de percurso da colecao e de quem a utiliza.

## Estrutura principal

- `Iterador`: declara como verificar e obter o proximo elemento;
- `Colecao`: declara como criar um iterador;
- `IteradorConcreto`: guarda a posicao e implementa o percurso;
- `ColecaoConcreta`: armazena os elementos e cria iteradores;
- `Main`: percorre a colecao usando somente o contrato do iterador.

## Consideracoes

- o iterador deve controlar corretamente o fim da colecao;
- defina o comportamento de `proximo` quando nao houver mais elementos;
- a colecao pode fornecer iteradores independentes para percursos simultaneos;
- em Java, muitas colecoes ja oferecem `java.util.Iterator`.
