public class Main {
    public static void main(String[] args) {
        Chamado chamado = new Chamado("A12", "Primeiro Chamado", "Arthur");
        chamado.resolver();
        chamado.iniciarAtendimento();
        chamado.aguardarCliente();
        chamado.resolver();
        chamado.responderCliente();
        chamado.resolver();
        chamado.cancelar();

        Chamado chamado2 = new Chamado("A21", "Segundo Chamado", "Arthur");
        chamado2.cancelar();
        chamado2.iniciarAtendimento();

    }
}