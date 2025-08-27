package JogoDaVelha;

import java.util.Scanner;

public class Jogo{
    public static Scanner entrada = new Scanner(System.in);
    public static boolean rodando = true;

    public static void main(String[] args) {
        while(rodando) {
            try {
                System.out.println("--------------");
                Tabuleiro.imprimirTabuleiro();
                System.out.println("--------------");

                System.out.print("Digite um campo de 1 a 9: ");
                Player.escolhaPlayer = entrada.nextInt();

                Player.jogadaPlayer(Player.escolhaPlayer);
                Tabuleiro.resultadoPartida();
                Tabuleiro.rodadasMaximas();
                if(!rodando) break;

                IA.jogadaIA();
                Tabuleiro.resultadoPartida();
                Tabuleiro.rodadasMaximas();
                if(!rodando) break;
            }
            catch (RuntimeException e){
                System.out.println(e.getMessage());
            }
        }

        System.out.println("--------------");
        Tabuleiro.imprimirTabuleiro();
        System.out.println("--------------");

        if(Tabuleiro.resultado.equals("Vitória do jogador.")){
            System.out.println(Tabuleiro.resultado);
        }else if(Tabuleiro.resultado.equals("Vitória da IA.")){
            System.out.println(Tabuleiro.resultado);
        }else{
            System.out.println("Empate");
        }

        System.out.println("Fim de jogo.");
        entrada.close();
        System.exit(0);
    }
}