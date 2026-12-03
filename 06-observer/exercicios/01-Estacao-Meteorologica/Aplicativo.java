public class Aplicativo implements Observador {
    @Override
    public void atualizar(float temperatura, float umidade) {
        System.out.printf("Aplicativo: nova leitura de %.1f C e %.1f%%%n", temperatura, umidade);
    }
}
