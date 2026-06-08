package Command;

// Esta é a classe que realmente sabe como fazer o trabalho (acender/apagar).
public class Luz {
    private String comodo;

    public Luz(String comodo) {
        this.comodo = comodo;
    }

    public void ligar() {
        System.out.println("A luz do(a) " + comodo + " está LIGADA.");
    }

    public void desligar() {
        System.out.println("A luz do(a) " + comodo + " está DESLIGADA.");
    }
}
