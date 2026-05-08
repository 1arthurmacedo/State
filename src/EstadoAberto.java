public class EstadoAberto implements EstadoChamado {
    @Override
    public void iniciarAtendimento(Chamado chamado) {
        chamado.setEstado(new EstadoEmAtendimento());
    }

    @Override
    public void aguardarCliente(Chamado chamado) {
        System.out.println("Não é possível aguardar o cliente em um chamado aberto.");
    }

    @Override
    public void responderCliente(Chamado chamado) {
        System.out.println("Não é possível responder o cliente em um chamado aberto.");
    }

    @Override
    public void resolver(Chamado chamado) {
        System.out.println("Não é possível resolver um chamado que ainda está aberto.");
    }

    @Override
    public void cancelar(Chamado chamado) {
        chamado.setEstado(new EstadoCancelado());
    }
}
