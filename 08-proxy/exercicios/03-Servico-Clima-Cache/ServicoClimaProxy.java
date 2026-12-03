import java.util.HashMap;
import java.util.Map;

public class ServicoClimaProxy implements ServicoClima {
    private final ServicoClima servicoReal;
    private final Map<String, String> cache = new HashMap<>();

    public ServicoClimaProxy(ServicoClima servicoReal) {
        this.servicoReal = servicoReal;
    }

    @Override
    public String consultar(String cidade) {
        if (cache.containsKey(cidade)) {
            System.out.println("Usando resultado em cache para " + cidade);
            return cache.get(cidade);
        }

        String resultado = servicoReal.consultar(cidade);
        cache.put(cidade, resultado);
        return resultado;
    }
}
