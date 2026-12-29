import xadrez.PartidaXadrez;
import xadrez.PecaXadrez;
import xadrez.PosicaoXadrez;

void main() {
    Scanner sc = new Scanner(System.in);

    PartidaXadrez partidaXadrez = new PartidaXadrez();

    while (true) {
        UI.printTabuleiro(partidaXadrez.getPecas());
        System.out.println();
        System.out.println("Posição de origem: ");
        PosicaoXadrez origem = UI.lerPosicaoXadrez(sc);
        
        System.out.println();
        System.out.println("Posicao destino");
        PosicaoXadrez destino = UI.lerPosicaoXadrez(sc);

        PecaXadrez pecaCaptudada = partidaXadrez.avaliacaoLance(origem, destino);

    }
}