public class Investidor implements Observador {
    private final String nome;

    public Investidor(String nome) {
        this.nome = nome;
    }

    @Override
    public void atualizar(String codigo, double valor) {
        System.out.printf("%s: %s agora vale R$ %.2f%n", nome, codigo, valor);
    }
}
