public class Painel implements Observador {
    @Override
    public void atualizar(float temperatura, float umidade) {
        System.out.printf("Painel: %.1f C, umidade de %.1f%%%n", temperatura, umidade);
    }
}
