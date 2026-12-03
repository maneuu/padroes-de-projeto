public class Luz {
    private final String comodo;
    private boolean ligada;

    public Luz(String comodo) {
        this.comodo = comodo;
    }

    public void ligar() {
        ligada = true;
        System.out.println("Luz da " + comodo + " ligada");
    }

    public void desligar() {
        ligada = false;
        System.out.println("Luz da " + comodo + " desligada");
    }

    public boolean estaLigada() {
        return ligada;
    }
}
