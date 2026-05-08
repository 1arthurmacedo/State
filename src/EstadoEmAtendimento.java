public class EstadoEmAtendimento implements EstadoChamado {
    @Override
    public void iniciarAtendimento(Chamado chamado) {
        System.out.println("Não é possível iniciar o chamado em um chamado em atendimento.");
    }

    @Override
    public void aguardarCliente(Chamado chamado) {
        chamado.setEstado(new EstadoAguardandoCliente());
    }

    @Override
    public void responderCliente(Chamado chamado) {
        System.out.println("Não é possível responder o cliente em um chamado em atendimento.");
    }

    @Override
    public void resolver(Chamado chamado) {
        chamado.setEstado(new EstadoResolvido());
    }

    @Override
    public void cancelar(Chamado chamado) {
        chamado.setEstado(new EstadoCancelado());
    }
}
