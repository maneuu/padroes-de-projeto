# Padrões de Projeto

Resumo rápido dos padrões estudados neste repositório.

## Strategy

**Use quando:** existem vários algoritmos para a mesma tarefa e você quer
trocar o comportamento sem alterar o contexto.

**Confusão comum:** Strategy é escolhido para variar um algoritmo; State muda
conforme o estado interno do objeto.

**Pegadinha:** criar estratégias demais para comportamentos que quase não
variam.

## State

**Use quando:** o comportamento de um objeto muda de acordo com seu estado
atual.

**Confusão comum:** não é apenas um `enum` com `if`; cada estado deve
concentrar seu próprio comportamento.

**Pegadinha:** esquecer de mudar o estado ou permitir transições inválidas.

## Template Method

**Use quando:** várias classes seguem o mesmo processo, mas algumas etapas
variam.

**Confusão comum:** a classe base define a ordem; as subclasses implementam
as etapas variáveis.

**Pegadinha:** deixar o método template sobrescritível e permitir que a ordem
seja quebrada.

## Chain of Responsibility

**Use quando:** vários objetos podem tratar uma solicitação em sequência.

**Confusão comum:** a cadeia tenta encontrar quem resolve; ela não é uma
execução obrigatória de todos os objetos.

**Pegadinha:** esquecer de encaminhar ou não tratar o fim da cadeia.

## Decorator

**Use quando:** você quer adicionar responsabilidades a um objeto sem alterar
sua classe.

**Confusão comum:** Decorator adiciona comportamentos; Strategy troca o
algoritmo principal.

**Pegadinha:** criar muitos decorators, deixando a ordem e o resultado final
difíceis de entender.

## Observer

**Use quando:** um objeto precisa avisar vários interessados sobre mudanças
sem acoplamento direto às classes concretas.

**Confusão comum:** o assunto gerencia notificações; os observadores decidem
como reagir a elas.

**Pegadinha:** criar vazamentos de registro ou notificações desnecessárias em
objetos que já não precisam ser atualizados.

## Command

**Use quando:** você quer encapsular uma solicitação, separar quem a dispara
de quem a executa ou armazená-la para desfazer, enfileirar ou agendar.

**Confusão comum:** o comando representa uma ação; o invocador apenas dispara
essa ação e o receptor realiza o trabalho.

**Pegadinha:** criar comandos e camadas extras para ações simples que não
precisam ser armazenadas nem desacopladas.

## Proxy

**Use quando:** você precisa controlar o acesso a um objeto, adiar sua criação
ou armazenar resultados sem mudar a interface usada pelo cliente.

**Confusão comum:** Proxy controla o acesso ao objeto; Decorator acrescenta
responsabilidades ao objeto.

**Pegadinha:** mudar o comportamento observável do serviço e quebrar o
contrato esperado pelo cliente.

## Adapter

**Use quando:** uma classe existente tem uma interface incompatível com a que
o cliente espera e voce precisa traduzir a comunicacao entre elas.

**Confusao comum:** Adapter converte interfaces; Proxy controla o acesso e
Decorator acrescenta responsabilidades.

**Pegadinha:** colocar regras de negocio no adaptador em vez de limitar-se a
traduzir chamadas e dados.

## Iterator

**Use quando:** voce quer percorrer elementos sem expor a estrutura interna
da colecao ou oferecer diferentes formas de percurso.

**Confusao comum:** a colecao armazena os dados; o iterador controla como eles
sao percorridos.

**Pegadinha:** nao definir claramente o comportamento do iterador ao chegar
ao fim da colecao.

## Resumo para escolher

```text
Vários algoritmos         -> Strategy
Comportamento por estado  -> State
Mesmo processo, etapas diferentes -> Template Method
Solicitação em sequência  -> Chain of Responsibility
Adicionar responsabilidades -> Decorator
Mudanças avisadas a vários objetos -> Observer
Solicitacao encapsulada como objeto -> Command
Controle de acesso a um objeto -> Proxy
Interfaces incompatíveis -> Adapter
Percorrer uma colecao sem expor sua estrutura -> Iterator
```