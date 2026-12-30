import java.util.InputMismatchException;

import xadrez.PartidaXadrez;
import xadrez.PecaXadrez;
import xadrez.PosicaoXadrez;
import xadrez.XadrezException;

void main() {
    Scanner sc = new Scanner(System.in);

    PartidaXadrez partidaXadrez = new PartidaXadrez();

    while (true) {
        try {
            UI.limpaTela();
            UI.printTabuleiro(partidaXadrez.getPecas());
            System.out.println();
            System.out.println("Posição de origem: ");
            PosicaoXadrez origem = UI.lerPosicaoXadrez(sc);

            boolean[][] movimentosPossiveis = partidaXadrez.movimentosPossiveis(origem);
            UI.limpaTela();
            UI.printTabuleiro(partidaXadrez.getPecas(), movimentosPossiveis);

            System.out.println();
            System.out.println("Posicao destino");
            PosicaoXadrez destino = UI.lerPosicaoXadrez(sc);

            PecaXadrez pecaCaptudada = partidaXadrez.avaliacaoLance(origem, destino);
        } catch (XadrezException e) {
            System.out.println(e.getMessage());
            sc.nextLine();
        } catch (InputMismatchException e) {
            System.out.println(e.getMessage());
            sc.nextLine();
        }
    }
}