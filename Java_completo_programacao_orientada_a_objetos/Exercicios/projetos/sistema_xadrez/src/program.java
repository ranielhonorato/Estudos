import java.util.InputMismatchException;

import xadrez.PartidaXadrez;
import xadrez.PecaXadrez;
import xadrez.PosicaoXadrez;
import xadrez.XadrezException;

void main() {
    Scanner sc = new Scanner(System.in);

    PartidaXadrez partidaXadrez = new PartidaXadrez();
    List<PecaXadrez> capturada = new ArrayList<>();

    while (!partidaXadrez.getCheckMate()) {
        try {
            UI.limpaTela();
            UI.desenharPartida(partidaXadrez, capturada);
            System.out.println();
            System.out.print("Posição de origem: ");
            PosicaoXadrez origem = UI.lerPosicaoXadrez(sc);

            boolean[][] movimentosPossiveis = partidaXadrez.movimentosPossiveis(origem);
            UI.limpaTela();
            UI.printTabuleiro(partidaXadrez.getPecas(), movimentosPossiveis);

            System.out.println();
            System.out.print("Posicao destino: ");
            PosicaoXadrez destino = UI.lerPosicaoXadrez(sc);

            PecaXadrez pecaCaptudada = partidaXadrez.avaliacaoLance(origem, destino);

            if(pecaCaptudada != null){
                capturada.add(pecaCaptudada);
            }

        } catch (XadrezException e) {
            System.out.println(e.getMessage());
            sc.nextLine();
        } catch (InputMismatchException e) {
            System.out.println(e.getMessage());
            sc.nextLine();
        }
    }
    UI.limpaTela();
    UI.desenharPartida(partidaXadrez, capturada);
}