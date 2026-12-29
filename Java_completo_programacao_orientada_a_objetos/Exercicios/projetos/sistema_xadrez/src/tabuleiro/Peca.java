package tabuleiro;

import java.nio.file.attribute.PosixFileAttributeView;

public abstract class Peca {
    protected Posicao posicao;
    private Tabuleiro tabuleiro;

    public Peca(Tabuleiro tabuleiro) {
        this.tabuleiro = tabuleiro;
    }

    protected Tabuleiro getTabuleiro() {
        return tabuleiro;
    }

    public abstract boolean[][] movimentosPossiveis();

    public boolean movientoPossivel(Posicao posicao) {
        return movimentosPossiveis()[posicao.getLinha()][posicao.getColuna()];
    }

    public boolean existeMovimentoPossivel(Posicao posicao) {
        boolean[][] matriz = movimentosPossiveis;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; i++) {
                if (matriz[i][j]) {
                    return true;
                }
            }
        }
        return false;
    }
}