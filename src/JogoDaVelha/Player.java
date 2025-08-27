package JogoDaVelha;

public class Player {
    public static int escolhaPlayer;

    public static void jogadaPlayer(int escolha){
        if(Tabuleiro.jogadas.contains(escolha)){
            throw new RuntimeException("Este campo já foi preenchido");
        }else {
            switch (escolha) {
                case 1:
                    Tabuleiro.tabuleiro[0][0] = 'X';
                    break;
                case 2:
                    Tabuleiro.tabuleiro[0][1] = 'X';
                    break;
                case 3:
                    Tabuleiro.tabuleiro[0][2] = 'X';
                    break;
                case 4:
                    Tabuleiro.tabuleiro[1][0] = 'X';
                    break;
                case 5:
                    Tabuleiro.tabuleiro[1][1] = 'X';
                    break;
                case 6:
                    Tabuleiro.tabuleiro[1][2] = 'X';
                    break;
                case 7:
                    Tabuleiro.tabuleiro[2][0] = 'X';
                    break;
                case 8:
                    Tabuleiro.tabuleiro[2][1] = 'X';
                    break;
                case 9:
                    Tabuleiro.tabuleiro[2][2] = 'X';
                    break;
                default:
                    throw new RuntimeException("Jogada Indefinida!");
            }
            Tabuleiro.jogadas.add(escolha);
        }
    }
}