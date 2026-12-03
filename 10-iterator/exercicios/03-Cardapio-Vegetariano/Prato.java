public class Prato {
    private final String nome;
    private final boolean vegetariano;

    public Prato(String nome, boolean vegetariano) {
        this.nome = nome;
        this.vegetariano = vegetariano;
    }

    public String getNome() {
        return nome;
    }

    public boolean isVegetariano() {
        return vegetariano;
    }
}
