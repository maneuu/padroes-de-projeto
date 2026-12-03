public class Main {
    public static void main(String[] args) {
        Cardapio cardapio = new Cardapio();
        cardapio.adicionar(new Prato("Salada", true));
        cardapio.adicionar(new Prato("Frango grelhado", false));
        cardapio.adicionar(new Prato("Risoto de legumes", true));

        Iterador<Prato> iterador = cardapio.criarIteradorVegetariano();
        while (iterador.temProximo()) {
            System.out.println(iterador.proximo().getNome());
        }
    }
}
