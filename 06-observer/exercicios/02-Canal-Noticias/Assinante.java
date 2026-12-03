public class Assinante implements Observador {
    private final String nome;

    public Assinante(String nome) {
        this.nome = nome;
    }

    @Override
    public void receberNoticia(String tema, String noticia) {
        System.out.println(nome + " recebeu [" + tema + "]: " + noticia);
    }
}
