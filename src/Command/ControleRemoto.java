package Command;

// O controle remoto guarda o comando associado ao botão.
// Ele não faz ideia se o comando liga uma luz, uma TV ou um portão.
public class ControleRemoto {
    private Comando botao;

    // Permite mudar dinamicamente o comando associado a este botão
    public void definirComando(Comando comando) {
        this.botao = comando;
    }

    // O usuário pressiona o botão físico do controle
    public void pressionarBotao() {
        if (botao != null) {
            botao.executar();
        } else {
            System.out.println("Nenhum comando configurado para este botão.");
        }
    }
}