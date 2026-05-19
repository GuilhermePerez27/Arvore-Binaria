package Arvores;

public class ArvoreBinaria {
    NoArvore raiz;

    public ArvoreBinaria() {
        this.raiz = null;
        System.out.println("Árvore Binária criada com sucesso");
    }

    // Métodos de inserção ============================================================

    public void inserir(Integer conteudo) {
        if(estaVazia()) {
            this.raiz = new NoArvore(conteudo);
        } else {
            inserirFolha(raiz, conteudo);
        }
    }

    private void inserirFolha(NoArvore aux, Integer conteudo) {
        if (conteudo < aux.getConteudo()) {
            if (aux.getEsquerdo() == null) {
                NoArvore novoNo = new NoArvore(conteudo);
                aux.setEsquerdo(novoNo);
            } else {
                inserirFolha(aux.getEsquerdo(), conteudo);
            }
        } else if (conteudo > aux.getConteudo()) {
            if (aux.getDireita() == null) {
                NoArvore novoNo = new NoArvore(conteudo);
                aux.setDireita(novoNo);
            } else {
                inserirFolha(aux.getDireita(), conteudo);
            }
        }
    }

    public void inserirIterativo(Integer conteudo) {
        NoArvore novoNo = new NoArvore(conteudo);
        if (estaVazia()) {
            this.raiz = novoNo;
        } else {
            NoArvore aux = this.raiz;
            while (true) {
                if (aux.getConteudo() > novoNo.getConteudo()) {
                    if (aux.getEsquerdo() == null) {
                        aux.setEsquerdo(novoNo);
                        return;
                    } else {
                        aux = aux.getEsquerdo();
                    }
                } else if (aux.getConteudo() == novoNo.getConteudo()) {
                    System.out.println("Não é possível a adição de Nós iguais");
                    return;
                } else {
                    if (aux.getDireita() == null) {
                        aux.setDireita(novoNo);
                        return;
                    } else {
                        aux = aux.getDireita();
                    }
                }
            }
        }
    }

    // Remoção de Nós ====================================================

    public void remover(Integer conteudo) {
        if (!existeNo(conteudo)) {
            System.out.println("O elemento que queires remover não existe na árvore");
        } else {
            NoArvore aux = this.raiz;
            this.raiz = removerRecursivo(aux, conteudo);
        }
    }

    private NoArvore removerRecursivo(NoArvore aux, Integer conteudo) {
        if (conteudo < aux.getConteudo()) {
            aux.setEsquerdo(removerRecursivo(aux.getEsquerdo(), conteudo));
        } else if (conteudo > aux.getConteudo()){
            aux.setDireita(removerRecursivo(aux.getDireita(), conteudo));
        } else {
            if (aux.getEsquerdo() == null && aux.getDireita() == null) {
                return null;
            } else if (aux.getDireita() == null) {
                return aux.getEsquerdo();
            } else if (aux.getEsquerdo() == null) {
                return aux.getDireita();
            } else {
                NoArvore menorNo = sucessor(aux.getDireita());
                aux.setConteudo(menorNo.getConteudo());
                aux.setDireita(removerRecursivo(aux.getDireita(), menorNo.getConteudo()));
            }
        }
        return aux;
    }

    public NoArvore sucessor(NoArvore aux) {
        while (aux.getEsquerdo() != null) {
            aux = aux.getEsquerdo();
        }
        return aux;
    }







    //Métodos de exibição =====================================================

    public void preOrdem(NoArvore no) {
        if (no == null) {
            return;
        }
        System.out.println(no.getConteudo());
        preOrdem(no.getEsquerdo());
        preOrdem(no.getDireita());
    }

    public void emOrdem(NoArvore no) {
        if (no == null) {
            return;
        }
        emOrdem(no.getEsquerdo());
        System.out.println(no.getConteudo());
        emOrdem(no.getDireita());
    }



    public void posOrdem(NoArvore no) {
        if (no == null) {
            return;
        }
        posOrdem(no.getEsquerdo());
        posOrdem(no.getDireita());
        System.out.println(no.getConteudo());
    }

    public void exibir(String percurso) {
        switch (percurso) {
            case "Pre":
                preOrdem(this.raiz);
                break;
            case "Em":
                emOrdem(this.raiz);
                break;
            case "Pos":
                posOrdem(this.raiz);
                break;
            default:
                System.out.println("Esta opção não existe");
                break;
        }
    }



    //Busca de um elemento =======================================================================

    public boolean existeNo(Integer elemento) {
        NoArvore aux = this.raiz;
        if (estaVazia()) {
            System.out.println("Esta Arvore binária não possui elementos");
            return false;
        } else {
            return existeNorecursivo(elemento, aux);
        }
    }

    private boolean existeNorecursivo(Integer elemento, NoArvore no) {

        if (no == null) {
            return false;
        }

        if (elemento == no.getConteudo()) {
            return true;
        } else if (elemento > no.getConteudo()) {
            return existeNorecursivo(elemento, no.getDireita());
        } else if (elemento < no.getConteudo()) {
            return existeNorecursivo(elemento, no.getEsquerdo());
        }
        return false;
    }

    // Metodo de verificação de árvore vazia ====================================

    public boolean estaVazia() {
        return this.raiz == null;
    }

    public boolean existe(Integer conteudo) {
        if (estaVazia()) {
            System.out.println("Não há conteúdos dentro da árvore");
            return false;
        } else {
            return true;
        }
    }

}


