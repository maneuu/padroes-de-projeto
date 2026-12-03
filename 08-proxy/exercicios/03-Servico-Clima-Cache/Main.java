public class Main {
    public static void main(String[] args) {
        ServicoClima servico = new ServicoClimaProxy(new ServicoClimaReal());

        System.out.println("Clima: " + servico.consultar("Recife"));
        System.out.println("Clima: " + servico.consultar("Recife"));
    }
}
