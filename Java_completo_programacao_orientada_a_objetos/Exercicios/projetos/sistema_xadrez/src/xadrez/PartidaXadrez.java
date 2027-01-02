package xadrez;

import tabuleiro.Bispo;
import tabuleiro.Peca;
import tabuleiro.Posicao;
import tabuleiro.Tabuleiro;
import xadrez.pecas.Cavalo;
import xadrez.pecas.Peao;
import xadrez.pecas.Rei;
import xadrez.pecas.Torre;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class PartidaXadrez {
    private int turno;
    private Cor jogadorAtual;
    private Tabuleiro tabuleiro;
    private boolean check;
    private boolean checkMate;

    private List<Peca> pecasNoTabuleiro = new ArrayList<>();
    private List<Peca> pecasCapturadas = new ArrayList<>();


    public PartidaXadrez() {
        tabuleiro = new Tabuleiro(8, 8);
        turno = 1;
        jogadorAtual = Cor.BRANCO;
        setupInicial();
    }

    public int getTurno() {
        return turno;
    }

    public Cor getJogadorAtual() {
        return jogadorAtual;
    }

    public boolean getCheck() {
        return check;
    }

    public boolean getCheckMate() {
        return checkMate;
    }


    public PecaXadrez[][] getPecas() {
        PecaXadrez[][] matriz = new PecaXadrez[tabuleiro.getLinhas()][tabuleiro.getColunas()];
        for (int i = 0; i < tabuleiro.getLinhas(); i++) {
            for (int j = 0; j < tabuleiro.getColunas(); j++) {
                matriz[i][j] = (PecaXadrez) tabuleiro.peca(i, j);
            }
        }
        return matriz;
    }

    private Peca fazerJogada(Posicao origem, Posicao destino) {
        PecaXadrez p = (PecaXadrez) tabuleiro.removePeca(origem);
        p.adicionandoContadorMovimento();
        Peca pecaCapturada = tabuleiro.removePeca(destino);
        tabuleiro.lugarPeca(p, destino);

        if (pecaCapturada != null) {
            pecasNoTabuleiro.remove(pecaCapturada);
            pecasCapturadas.add(pecaCapturada);
        }

        return pecaCapturada;
    }

    private void desfazerJogada(Posicao origem, Posicao destino, Peca pecaCapturada) {
        PecaXadrez p = (PecaXadrez) tabuleiro.removePeca(destino);
        p.diminuindoContadorMovimento();
        tabuleiro.lugarPeca(p, origem);

        if (pecaCapturada != null) {
            tabuleiro.lugarPeca(pecaCapturada, destino);
            pecasCapturadas.remove(pecaCapturada);
            pecasNoTabuleiro.add(pecaCapturada);
        }

    }

    private void validarPosicaoOrigem(Posicao posicao) {
        if (!tabuleiro.temPeca(posicao)) {
            throw new XadrezException("Não existe peça na posição de origem");
        }
        if (jogadorAtual != ((PecaXadrez) tabuleiro.peca(posicao)).getCor()) {
            throw new XadrezException("A peça escolhida não é sua!");
        }
        if (!tabuleiro.peca(posicao).existeMovimentoPossivel()) {
            throw new XadrezException("Não existe movimentos possiveis para a peça escolhida");
        }
    }

    private void validarPosicaoDestino(Posicao origem, Posicao destino) {
        if (!tabuleiro.peca(origem).movimentoPossivel(destino)) {
            throw new XadrezException("A peça escolhida não pode se mover para a posição de destino!");
        }
    }

    public boolean[][] movimentosPossiveis(PosicaoXadrez posicaoOrigem) {
        Posicao posicao = posicaoOrigem.paraPosicao();
        validarPosicaoOrigem(posicao);
        return tabuleiro.peca(posicao).movimentosPossiveis();
    }

    public PecaXadrez avaliacaoLance(PosicaoXadrez posicaoOrigem, PosicaoXadrez posicaoDestino) {
        Posicao origem = posicaoOrigem.paraPosicao();
        Posicao destino = posicaoDestino.paraPosicao();
        validarPosicaoOrigem(origem);
        validarPosicaoDestino(origem, destino);
        Peca pecaCapturada = fazerJogada(origem, destino);

        if (testeCheck(jogadorAtual)) {
            desfazerJogada(origem, destino, pecaCapturada);
            throw new XadrezException("Você não pode se colocar em check");
        }

        check = (testeCheck(oponente(jogadorAtual))) ? true : false;
        if (testeCheckMate(oponente(jogadorAtual))) {
            checkMate = true;
        } else {
            proximoTurno0();
        }
        return (PecaXadrez) pecaCapturada;
    }

    private void proximoTurno0() {
        turno++;
        jogadorAtual = (jogadorAtual == Cor.BRANCO) ? Cor.PRETO : Cor.BRANCO;
    }

    private Cor oponente(Cor cor) {
        return (cor == Cor.BRANCO) ? Cor.PRETO : Cor.BRANCO;
    }

    private PecaXadrez rei(Cor cor) {
        List<Peca> list = pecasNoTabuleiro.stream().filter(x -> ((PecaXadrez) x).getCor() == cor).collect(Collectors.toList());
        for (Peca p : list) {
            if (p instanceof Rei) {
                return (PecaXadrez) p;
            }
        }
        throw new IllegalStateException("Não existe o rei da cor " + cor + " no tabuleiro");
    }

    private boolean testeCheck(Cor cor) {
        Posicao posicaoRei = rei(cor).getPosicaoXadrez().paraPosicao();
        List<Peca> pecasOpenentes = pecasNoTabuleiro.stream().filter(x -> ((PecaXadrez) x).getCor() == oponente(cor)).collect(Collectors.toList());
        for (Peca p : pecasOpenentes) {
            boolean[][] matriz = p.movimentosPossiveis();
            if (matriz[posicaoRei.getlinha()][posicaoRei.getColuna()]) {
                return true;
            }
        }
        return false;
    }

    private boolean testeCheckMate(Cor cor) {
        if (!testeCheck(cor)) {
            return false;
        }
        List<Peca> list = pecasNoTabuleiro.stream().filter(x -> ((PecaXadrez) x).getCor() == cor).collect(Collectors.toList());
        for (Peca p : list) {
            boolean[][] matriz = p.movimentosPossiveis();
            for (int i = 0; i < tabuleiro.getLinhas(); i++) {
                for (int j = 0; j < tabuleiro.getColunas(); j++) {
                    if (matriz[i][j]) {
                        Posicao origem = ((PecaXadrez) p).getPosicaoXadrez().paraPosicao();
                        Posicao destino = new Posicao(i, j);
                        Peca pecaCapturada = fazerJogada(origem, destino);
                        boolean testeCheck = testeCheck(cor);
                        desfazerJogada(origem, destino, pecaCapturada);
                        if (!testeCheck) {
                            return false;
                        }
                    }
                }

            }
        }
        return true;
    }

    private void novoLugarPeca(char coluna, int linha, PecaXadrez peca) {
        tabuleiro.lugarPeca(peca, new PosicaoXadrez(coluna, linha).paraPosicao());
        pecasNoTabuleiro.add(peca);
    }

    private void setupInicial() {
        novoLugarPeca('a', 1, new Torre(tabuleiro, Cor.BRANCO));
        novoLugarPeca('b', 1, new Cavalo(tabuleiro, Cor.BRANCO));
        novoLugarPeca('c', 1, new Bispo(tabuleiro, Cor.BRANCO));
        //novoLugarPeca('d', 1, new Rainha(tabuleiro, Cor.BRANCO));
        novoLugarPeca('e', 1, new Rei(tabuleiro, Cor.BRANCO));
        novoLugarPeca('f', 1, new Bispo(tabuleiro, Cor.BRANCO));
        novoLugarPeca('g', 1, new Cavalo(tabuleiro, Cor.BRANCO));
        novoLugarPeca('h', 1, new Torre(tabuleiro, Cor.BRANCO));
        novoLugarPeca('a', 2, new Peao(tabuleiro, Cor.BRANCO));
        novoLugarPeca('b', 2, new Peao(tabuleiro, Cor.BRANCO));
        novoLugarPeca('c', 2, new Peao(tabuleiro, Cor.BRANCO));
        novoLugarPeca('d', 2, new Peao(tabuleiro, Cor.BRANCO));
        novoLugarPeca('e', 2, new Peao(tabuleiro, Cor.BRANCO));
        novoLugarPeca('f', 2, new Peao(tabuleiro, Cor.BRANCO));
        novoLugarPeca('g', 2, new Peao(tabuleiro, Cor.BRANCO));
        novoLugarPeca('h', 2, new Peao(tabuleiro, Cor.BRANCO));

        novoLugarPeca('a', 8, new Torre(tabuleiro, Cor.PRETO));
        novoLugarPeca('b', 8, new Cavalo(tabuleiro, Cor.PRETO));
        novoLugarPeca('c', 8, new Bispo(tabuleiro, Cor.PRETO));
       // novoLugarPeca('d', 8, new Rainha(tabuleiro, Cor.PRETO));
        novoLugarPeca('e', 8, new Rei(tabuleiro, Cor.PRETO));
        novoLugarPeca('f', 8, new Bispo(tabuleiro, Cor.PRETO));
        novoLugarPeca('g', 8, new Cavalo(tabuleiro, Cor.PRETO));
        novoLugarPeca('h', 8, new Torre(tabuleiro, Cor.PRETO));
        novoLugarPeca('a', 7, new Peao(tabuleiro, Cor.PRETO));
        novoLugarPeca('b', 7, new Peao(tabuleiro, Cor.PRETO));
        novoLugarPeca('c', 7, new Peao(tabuleiro, Cor.PRETO));
        novoLugarPeca('d', 7, new Peao(tabuleiro, Cor.PRETO));
        novoLugarPeca('e', 7, new Peao(tabuleiro, Cor.PRETO));
        novoLugarPeca('f', 7, new Peao(tabuleiro, Cor.PRETO));
        novoLugarPeca('g', 7, new Peao(tabuleiro, Cor.PRETO));
        novoLugarPeca('h', 7, new Peao(tabuleiro, Cor.PRETO));
    }
}
