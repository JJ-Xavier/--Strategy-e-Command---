package Command;

import java.util.Scanner;

public class MainCommand {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Criamos o receptor real (A luz do quarto, por exemplo)
        Luz luzQuarto = new Luz("Quarto");

        // 2. Criamos os comandos encapsulando a nossa luz
        Comando ligarControle = new ComandoLigarLuz(luzQuarto);
        Comando desligarControle = new ComandoDesligarLuz(luzQuarto);

        // 3. Criamos o invocador (O controle remoto)
        ControleRemoto controle = new ControleRemoto();

        System.out.println("--- SISTEMA DE AUTOMAÇÃO (COMMAND) ---");

        boolean rodando = true;
        while (rodando) {
            System.out.println("\n------------------------------------");
            System.out.println("CONTROLE REMOTO - MENU:");
            System.out.println("1 - Apertar botão para LIGAR a luz");
            System.out.println("2 - Apertar botão para DESLIGAR a luz");
            System.out.println("3 - Sair do programa");
            System.out.print("Escolha uma ação: ");

            int opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    // Configuramos o controle dinamicamente com o comando de LIGAR
                    controle.definirComando(ligarControle);
                    System.out.println("\n[Sinal enviado do controle...]");
                    controle.pressionarBotao(); // Executa o comando configurado
                    break;

                case 2:
                    // Configuramos o mesmo controle com o comando de DESLIGAR
                    controle.definirComando(desligarControle);
                    System.out.println("\n[Sinal enviado do controle...]");
                    controle.pressionarBotao(); // Executa o comando configurado
                    break;

                case 3:
                    System.out.println("\nDesligando sistema de automação... Até logo!");
                    rodando = false; // Quebra o loop e encerra o programa
                    break;

                default:
                    System.out.println("\nOpção inválida no controle remoto!");
                    break;
            }
        }

        scanner.close();
    }
}