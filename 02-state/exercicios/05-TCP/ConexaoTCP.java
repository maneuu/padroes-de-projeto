public class ConexaoTCP {
    private EstadoTCP estado;

    public ConexaoTCP() {
        this.estado = new Fechada();
        estado.exibirStatus();
    }

    public void ouvir() {
        estado.ouvir(this);
    }

    public void conectar() {
        estado.conectar(this);
    }

    public void fechar() {
        estado.fechar(this);
    }

    public void definirEstado(EstadoTCP estado) {
        this.estado = estado;
        estado.exibirStatus();
    }
}
