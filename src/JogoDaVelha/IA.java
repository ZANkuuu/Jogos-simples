package JogoDaVelha;

import java.util.Random;

public class IA {
    private static Random numeroAleatorio = new Random();

    public static void jogadaIA(){
        int escolhaIA = numeroAleatorio.nextInt(9)+1;
        if(Tabuleiro.jogadas.contains(escolhaIA)){
            jogadaIA();
        }else{
            switch (escolhaIA) {
                case 1:
                    Tabuleiro.tabuleiro[0][0] = 'O';
                    break;
                case 2:
                    Tabuleiro.tabuleiro[0][1] = 'O';
                    break;
                case 3:
                    Tabuleiro.tabuleiro[0][2] = 'O';
                    break;
                case 4:
                    Tabuleiro.tabuleiro[1][0] = 'O';
                    break;
                case 5:
                    Tabuleiro.tabuleiro[1][1] = 'O';
                    break;
                case 6:
                    Tabuleiro.tabuleiro[1][2] = 'O';
                    break;
                case 7:
                    Tabuleiro.tabuleiro[2][0] = 'O';
                    break;
                case 8:
                    Tabuleiro.tabuleiro[2][1] = 'O';
                    break;
                case 9:
                    Tabuleiro.tabuleiro[2][2] = 'O';
                    break;
            }
            Tabuleiro.jogadas.add(escolhaIA);
        }
    }
}