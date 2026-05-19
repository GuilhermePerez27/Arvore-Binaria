package Arvores;

public class Main {
    static void main(String[] args) {
        ArvoreBinaria arvore = new ArvoreBinaria();
        arvore.inserir(2);
        arvore.inserir(3);
        arvore.inserir(67);
        arvore.remover(2);
        arvore.exibir("Pos");

    }
}
