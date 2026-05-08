public class Chamado {
    private String codigo;
    private String descricao;
    private String solicitante;
    private EstadoChamado estadoAtual = new EstadoAberto();

    public Chamado(String codigo, String descricao, String solicitante) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.solicitante = solicitante;
    }

    public void iniciarAtendimento() {
        estadoAtual.iniciarAtendimento(this);
    }
    public void aguardarCliente() {
        estadoAtual.aguardarCliente(this);
    }
    public void responderCliente() {
        estadoAtual.responderCliente(this);
    }
    public void resolver() {
        estadoAtual.resolver(this);
    }
    public void cancelar() {
        estadoAtual.cancelar(this);
    }
    public void setEstado(EstadoChamado estado) {
        estadoAtual = estado;
    }
}
