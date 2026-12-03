public class ServicoClimaReal implements ServicoClima {
    @Override
    public String consultar(String cidade) {
        System.out.println("Consultando servico externo para " + cidade);
        return "24 C";
    }
}
