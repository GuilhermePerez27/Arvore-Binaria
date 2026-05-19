package Arvores;

public class NoArvore {
    Integer conteudo;
    NoArvore direita;
    NoArvore esquerdo;


    public NoArvore(Integer conteudo) {
        this.conteudo = conteudo;
        this.direita = null;
    }

    public Integer getConteudo() {
        return conteudo;
    }

    public void setConteudo(Integer conteudo) {
        this.conteudo = conteudo;
    }

    public NoArvore getDireita() {
        return direita;
    }

    public void setDireita(NoArvore direita) {
        this.direita = direita;
    }

    public NoArvore getEsquerdo() {
        return esquerdo;
    }

    public void setEsquerdo(NoArvore esquerdo) {
        this.esquerdo = esquerdo;
    }
}
