package xadrez.pecas;

import tabuleiro.Posicao;
import tabuleiro.Tabuleiro;
import xadrez.Cor;
import xadrez.PecaXadrez;

public class Bispo extends PecaXadrez {


    public Bispo(Tabuleiro tabuleiro, Cor cor) {
        super(tabuleiro, cor);
    }

    @Override
    public boolean[][] movimentosPossiveis() {
        boolean[][] matriz = new boolean[getTabuleiro().getLinhas()][getTabuleiro().getColunas()];

        Posicao p = new Posicao(0,0);

        // Noroeste
        p.setValores(posicao.getlinha() - 1, posicao.getColuna() - 1);
        while (getTabuleiro ().existePosicao(p) && !getTabuleiro().temPeca(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
            p.setValores(p.getlinha() - 1, p.getColuna() - 1);
        }
        if (getTabuleiro().existePosicao(p) && existePecaOpenente(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        // Nordeste
        p.setValores(posicao.getlinha() - 1, posicao.getColuna() + 1);
        while (getTabuleiro ().existePosicao(p) && !getTabuleiro().temPeca(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
            p.setValores(p.getlinha()- 1, p.getColuna() + 1);
        }
        if (getTabuleiro().existePosicao(p) && existePecaOpenente(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        // Sudeste
        p.setValores(posicao.getlinha() + 1, posicao.getColuna() + 1);
        while (getTabuleiro ().existePosicao(p) && !getTabuleiro().temPeca(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
            p.setValores(p.getlinha()+ 1, p.getColuna() + 1);
        }
        if (getTabuleiro().existePosicao(p) && existePecaOpenente(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        // Sudoeste
        p.setValores(posicao.getlinha() + 1, posicao.getColuna() - 1);
        while (getTabuleiro ().existePosicao(p) && !getTabuleiro().temPeca(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
            p.setValores(p.getlinha()+ 1, p.getColuna() - 1);
        }
        if (getTabuleiro().existePosicao(p) && existePecaOpenente(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        return matriz;
    }

    @Override
    public String toString() {
        return "\u265D";
    }
}
