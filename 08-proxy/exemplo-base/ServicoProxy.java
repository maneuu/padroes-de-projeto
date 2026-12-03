public class ServicoProxy implements Servico {
    private ServicoReal servicoReal;

    @Override
    public void executar() {
        if (servicoReal == null) {
            servicoReal = new ServicoReal();
        }
        System.out.println("Proxy: preparando acesso ao servico");
        servicoReal.executar();
    }
}
