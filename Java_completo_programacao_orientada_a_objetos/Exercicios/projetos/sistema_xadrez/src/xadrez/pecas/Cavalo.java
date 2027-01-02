package xadrez.pecas;

import tabuleiro.Posicao;
import tabuleiro.Tabuleiro;
import xadrez.Cor;
import xadrez.PecaXadrez;

public class Cavalo extends PecaXadrez {
    public Cavalo(Tabuleiro tabuleiro, Cor cor) {
        super(tabuleiro, cor);
    }

    private boolean podeMover(Posicao posicao){
        PecaXadrez p = (PecaXadrez) getTabuleiro().peca(posicao);
        return p == null || p.getCor() != getCor();
    }

    @Override
    public boolean[][] movimentosPossiveis(){
        boolean[][] matriz = new boolean[getTabuleiro().getLinhas()][getTabuleiro().getColunas()];

        Posicao p = new Posicao(0,0);

        p.setValores(posicao.getlinha() - 1, posicao.getColuna() - 2);
        if (getTabuleiro().existePosicao(p) && podeMover(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        p.setValores(posicao.getlinha() - 2, posicao.getColuna() - 1
        );
        if (getTabuleiro().existePosicao(p) && podeMover(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        p.setValores(posicao.getlinha() - 2, posicao.getColuna() + 1);
        if (getTabuleiro().existePosicao(p) && podeMover(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        p.setValores(posicao.getlinha() - 1, posicao.getColuna() + 2);
        if (getTabuleiro().existePosicao(p) && podeMover(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        p.setValores(posicao.getlinha() + 1, posicao.getColuna() + 2);
        if (getTabuleiro().existePosicao(p) && podeMover(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        p.setValores(posicao.getlinha() + 2, posicao.getColuna() + 1);
        if (getTabuleiro().existePosicao(p) && podeMover(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        p.setValores(posicao.getlinha() + 2, posicao.getColuna() - 1);
        if (getTabuleiro().existePosicao(p) && podeMover(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        p.setValores(posicao.getlinha() + 1, posicao.getColuna() - 2);
        if (getTabuleiro().existePosicao(p) && podeMover(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
        }
        return matriz;
    }

    @Override
    public String toString() {
        return "\u265E";
    }
}
