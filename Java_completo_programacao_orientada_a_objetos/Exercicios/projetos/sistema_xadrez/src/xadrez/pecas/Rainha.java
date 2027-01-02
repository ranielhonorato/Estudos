package xadrez.pecas;

import tabuleiro.Peca;
import tabuleiro.Posicao;
import tabuleiro.Tabuleiro;
import xadrez.Cor;
import xadrez.PecaXadrez;

public class Rainha extends PecaXadrez {

    public Rainha(Tabuleiro tabuleiro, Cor cor) {
        super(tabuleiro, cor);
    }

    @Override
    public boolean[][] movimentosPossiveis() {
        boolean[][] matriz = new boolean[getTabuleiro().getLinhas()][getTabuleiro().getColunas()];

        Posicao p = new Posicao(0, 0);

        // acima da peça
        p.setValores(posicao.getlinha() - 1, posicao.getColuna());
        while (getTabuleiro().existePosicao(p) && !getTabuleiro().temPeca(p)) {
            matriz[p.getlinha()][p.getColuna()] = true;
            p.setLinha(p.getlinha() - 1);
        }
        if (getTabuleiro().existePosicao(p) && existePecaOpenente(p)) {
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        // esquerda da peca
        p.setValores(posicao.getlinha(), posicao.getColuna() - 1);
        while (getTabuleiro().existePosicao(p) && !getTabuleiro().temPeca(p)) {
            matriz[p.getlinha()][p.getColuna()] = true;
            p.setColuna(p.getColuna() - 1);
        }
        if (getTabuleiro().existePosicao(p) && existePecaOpenente(p)) {
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        // direita da peca
        p.setValores(posicao.getlinha(), posicao.getColuna() + 1);
        while (getTabuleiro().existePosicao(p) && !getTabuleiro().temPeca(p)) {
            matriz[p.getlinha()][p.getColuna()] = true;
            p.setColuna(p.getColuna() + 1);
        }
        if (getTabuleiro().existePosicao(p) && existePecaOpenente(p)) {
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        // para baixo
        p.setValores(posicao.getlinha() + 1, posicao.getColuna());
        while (getTabuleiro().existePosicao(p) && !getTabuleiro().temPeca(p)) {
            matriz[p.getlinha()][p.getColuna()] = true;
            p.setLinha(p.getlinha() + 1);
        }
        if (getTabuleiro().existePosicao(p) && existePecaOpenente(p)) {
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        // Noroeste
        p.setValores(posicao.getlinha() - 1, posicao.getColuna() - 1);
        while (getTabuleiro().existePosicao(p) && !getTabuleiro().temPeca(p)) {
            matriz[p.getlinha()][p.getColuna()] = true;
            p.setValores(p.getlinha() - 1, p.getColuna() - 1);
        }
        if (getTabuleiro().existePosicao(p) && existePecaOpenente(p)) {
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        // Nordeste
        p.setValores(posicao.getlinha() - 1, posicao.getColuna() + 1);
        while (getTabuleiro().existePosicao(p) && !getTabuleiro().temPeca(p)) {
            matriz[p.getlinha()][p.getColuna()] = true;
            p.setValores(p.getlinha() - 1, p.getColuna() + 1);
        }
        if (getTabuleiro().existePosicao(p) && existePecaOpenente(p)) {
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        // Sudeste
        p.setValores(posicao.getlinha() + 1, posicao.getColuna() + 1);
        while (getTabuleiro().existePosicao(p) && !getTabuleiro().temPeca(p)) {
            matriz[p.getlinha()][p.getColuna()] = true;
            p.setValores(p.getlinha() + 1, p.getColuna() + 1);
        }
        if (getTabuleiro().existePosicao(p) && existePecaOpenente(p)) {
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        // Sudoeste
        p.setValores(posicao.getlinha() + 1, posicao.getColuna() - 1);
        while (getTabuleiro().existePosicao(p) && !getTabuleiro().temPeca(p)) {
            matriz[p.getlinha()][p.getColuna()] = true;
            p.setValores(p.getlinha() + 1, p.getColuna() - 1);
        }
        if (getTabuleiro().existePosicao(p) && existePecaOpenente(p)) {
            matriz[p.getlinha()][p.getColuna()] = true;
        }
        return matriz;
    }

    @Override
    public String toString() {
        return "\u265B";
    }
}
