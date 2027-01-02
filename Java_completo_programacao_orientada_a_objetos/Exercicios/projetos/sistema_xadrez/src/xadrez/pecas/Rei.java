package xadrez.pecas;

import tabuleiro.Posicao;
import tabuleiro.Tabuleiro;
import xadrez.Cor;
import xadrez.PecaXadrez;

public class Rei extends PecaXadrez {

    public Rei(Tabuleiro tabuleiro, Cor cor) {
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

        // acima da peca
        p.setValores(posicao.getlinha() - 1, posicao.getColuna());
        if (getTabuleiro().existePosicao(p) && podeMover(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        // abaixo da peca
        p.setValores(posicao.getlinha() + 1, posicao.getColuna());
        if (getTabuleiro().existePosicao(p) && podeMover(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        // para esquerda
        p.setValores(posicao.getlinha(), posicao.getColuna() - 1);
        if (getTabuleiro().existePosicao(p) && podeMover(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        // para direita
        p.setValores(posicao.getlinha(), posicao.getColuna() + 1);
        if (getTabuleiro().existePosicao(p) && podeMover(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        // para noroeste
        p.setValores(posicao.getlinha() - 1, posicao.getColuna() - 1);
        if (getTabuleiro().existePosicao(p) && podeMover(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        // para nordeste
        p.setValores(posicao.getlinha() - 1, posicao.getColuna() + 1);
        if (getTabuleiro().existePosicao(p) && podeMover(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        // sudoeste
        p.setValores(posicao.getlinha() + 1, posicao.getColuna() - 1);
        if (getTabuleiro().existePosicao(p) && podeMover(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
        }

        // para sudeste
        p.setValores(posicao.getlinha() + 1, posicao.getColuna() + 1);
        if (getTabuleiro().existePosicao(p) && podeMover(p)){
            matriz[p.getlinha()][p.getColuna()] = true;
        }
        return matriz;
    }

    @Override
    public String toString(){
        return "\u265A";
    }
}
