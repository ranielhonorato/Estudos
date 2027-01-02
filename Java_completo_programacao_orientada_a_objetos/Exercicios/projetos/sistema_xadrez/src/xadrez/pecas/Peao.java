package xadrez.pecas;

import tabuleiro.Posicao;
import tabuleiro.Tabuleiro;
import xadrez.Cor;
import xadrez.PecaXadrez;

public class Peao extends PecaXadrez {

    public Peao(Tabuleiro tabuleiro, Cor cor) {
        super(tabuleiro, cor);
    }

    @Override
    public boolean[][] movimentosPossiveis() {
        boolean[][] matriz = new boolean[getTabuleiro().getLinhas()][getTabuleiro().getColunas()];

        Posicao p = new Posicao(0, 0);

        if (getCor() == Cor.BRANCO) {
            p.setValores(posicao.getlinha() - 1, posicao.getColuna());
            if (getTabuleiro().existePosicao(p) && !getTabuleiro().temPeca(p)) {
                matriz[p.getlinha()][p.getColuna()] = true;
            }
            p.setValores(posicao.getlinha() - 2, posicao.getColuna());
            Posicao p2 = new Posicao(posicao.getlinha() - 1, posicao.getColuna());
            if (getTabuleiro().existePosicao(p) && !getTabuleiro().temPeca(p) && getTabuleiro().existePosicao(p2) && !getTabuleiro().temPeca(p2) && getContadorMovimento() == 0) {
                matriz[p.getlinha()][p.getColuna()] = true;
            }
            p.setValores(posicao.getlinha() - 1, posicao.getColuna() - 1);
            if (getTabuleiro().existePosicao(p) && existePecaOpenente(p)) {
                matriz[p.getlinha()][p.getColuna()] = true;
            }
            p.setValores(posicao.getlinha() - 1, posicao.getColuna() + 1);
            if (getTabuleiro().existePosicao(p) && existePecaOpenente(p)) {
                matriz[p.getlinha()][p.getColuna()] = true;
            }
        } else {
            p.setValores(posicao.getlinha() + 1, posicao.getColuna());
            if (getTabuleiro().existePosicao(p) && !getTabuleiro().temPeca(p)) {
                matriz[p.getlinha()][p.getColuna()] = true;
            }
            p.setValores(posicao.getlinha() + 2, posicao.getColuna());
            Posicao p2 = new Posicao(posicao.getlinha() + 1, posicao.getColuna());
            if (getTabuleiro().existePosicao(p) && !getTabuleiro().temPeca(p) && getTabuleiro().existePosicao(p2) && !getTabuleiro().temPeca(p2) && getContadorMovimento() == 0) {
                matriz[p.getlinha()][p.getColuna()] = true;
            }
            p.setValores(posicao.getlinha() + 1, posicao.getColuna() - 1);
            if (getTabuleiro().existePosicao(p) && existePecaOpenente(p)) {
                matriz[p.getlinha()][p.getColuna()] = true;
            }
            p.setValores(posicao.getlinha() + 1, posicao.getColuna() + 1);
            if (getTabuleiro().existePosicao(p) && existePecaOpenente(p)) {
                matriz[p.getlinha()][p.getColuna()] = true;
            }
        }
        return matriz;
    }

    @Override
    public String toString() {
        return "\u265F";
    }
}

