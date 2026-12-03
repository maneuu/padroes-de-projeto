public class Main {
    public static void main(String[] args) {
        Imagem imagem = new ImagemProxy("paisagem.jpg");
        System.out.println("Proxy criado; imagem ainda nao carregada");

        imagem.exibir();
        imagem.exibir();
    }
}
