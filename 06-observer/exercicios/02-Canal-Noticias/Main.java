public class Main {
    public static void main(String[] args) {
        CanalNoticias canal = new CanalNoticias();
        Assinante ana = new Assinante("Ana");
        Assinante bruno = new Assinante("Bruno");

        canal.inscrever(ana);
        canal.inscrever(bruno);
        canal.publicar("Tecnologia", "Novo modelo de celular lancado");

        canal.cancelar(bruno);
        canal.publicar("Esportes", "Time local vence o campeonato");
    }
}
