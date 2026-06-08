package Command;

public class ComandoLigarLuz implements Comando {
    private Luz luz; // Mantém uma referência para o receptor

    public ComandoLigarLuz(Luz luz) {
        this.luz = luz;
    }

    @Override
    public void executar() {
        luz.ligar(); // Encapsula a chamada do método real do receptor
    }
}