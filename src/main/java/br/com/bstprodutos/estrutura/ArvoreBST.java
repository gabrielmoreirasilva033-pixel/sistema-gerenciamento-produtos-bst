package br.com.bstprodutos.estrutura;

import br.com.bstprodutos.model.Produto;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementação manual de Árvore Binária de Busca (BST).
 * A chave de ordenação é o código do produto.
 */
public class ArvoreBST {
    private static class No {
        Produto produto;
        No esquerda;
        No direita;

        No(Produto produto) {
            this.produto = produto;
        }
    }

    private No raiz;

    public boolean estaVazia() {
        return raiz == null;
    }

    public boolean inserir(Produto produto) {
        if (produto == null) return false;
        if (raiz == null) {
            raiz = new No(produto);
            return true;
        }

        No atual = raiz;
        while (true) {
            if (produto.getCodigo() == atual.produto.getCodigo()) {
                return false; // Não permite códigos duplicados.
            } else if (produto.getCodigo() < atual.produto.getCodigo()) {
                if (atual.esquerda == null) {
                    atual.esquerda = new No(produto);
                    return true;
                }
                atual = atual.esquerda;
            } else {
                if (atual.direita == null) {
                    atual.direita = new No(produto);
                    return true;
                }
                atual = atual.direita;
            }
        }
    }

    public Produto buscar(int codigo) {
        No atual = raiz;
        while (atual != null) {
            if (codigo == atual.produto.getCodigo()) return atual.produto;
            atual = codigo < atual.produto.getCodigo() ? atual.esquerda : atual.direita;
        }
        return null;
    }

    public boolean remover(int codigo) {
        if (buscar(codigo) == null) return false;
        raiz = removerRecursivo(raiz, codigo);
        return true;
    }

    private No removerRecursivo(No no, int codigo) {
        if (no == null) return null;

        if (codigo < no.produto.getCodigo()) {
            no.esquerda = removerRecursivo(no.esquerda, codigo);
        } else if (codigo > no.produto.getCodigo()) {
            no.direita = removerRecursivo(no.direita, codigo);
        } else {
            // Caso 1: nó folha ou caso 2: nó com apenas um filho.
            if (no.esquerda == null) return no.direita;
            if (no.direita == null) return no.esquerda;

            // Caso 3: dois filhos. Usa o sucessor em-ordem.
            No sucessor = menorNo(no.direita);
            no.produto = sucessor.produto;
            no.direita = removerRecursivo(no.direita, sucessor.produto.getCodigo());
        }
        return no;
    }

    private No menorNo(No no) {
        while (no != null && no.esquerda != null) no = no.esquerda;
        return no;
    }

    private No maiorNo(No no) {
        while (no != null && no.direita != null) no = no.direita;
        return no;
    }

    public Produto consultarMinimo() {
        No no = menorNo(raiz);
        return no == null ? null : no.produto;
    }

    public Produto consultarMaximo() {
        No no = maiorNo(raiz);
        return no == null ? null : no.produto;
    }

    /** Altura em quantidade de níveis: árvore vazia = 0; raiz isolada = 1. */
    public int altura() {
        return alturaRecursiva(raiz);
    }

    private int alturaRecursiva(No no) {
        if (no == null) return 0;
        return 1 + Math.max(alturaRecursiva(no.esquerda), alturaRecursiva(no.direita));
    }

    public List<Produto> emOrdem() {
        List<Produto> lista = new ArrayList<>();
        emOrdemRecursivo(raiz, lista);
        return lista;
    }

    private void emOrdemRecursivo(No no, List<Produto> lista) {
        if (no == null) return;
        emOrdemRecursivo(no.esquerda, lista);
        lista.add(no.produto);
        emOrdemRecursivo(no.direita, lista);
    }

    public List<Produto> preOrdem() {
        List<Produto> lista = new ArrayList<>();
        preOrdemRecursivo(raiz, lista);
        return lista;
    }

    private void preOrdemRecursivo(No no, List<Produto> lista) {
        if (no == null) return;
        lista.add(no.produto);
        preOrdemRecursivo(no.esquerda, lista);
        preOrdemRecursivo(no.direita, lista);
    }

    public List<Produto> posOrdem() {
        List<Produto> lista = new ArrayList<>();
        posOrdemRecursivo(raiz, lista);
        return lista;
    }

    private void posOrdemRecursivo(No no, List<Produto> lista) {
        if (no == null) return;
        posOrdemRecursivo(no.esquerda, lista);
        posOrdemRecursivo(no.direita, lista);
        lista.add(no.produto);
    }

    /** Representação hierárquica simples para exibição na interface. */
    public String representarArvore() {
        if (raiz == null) return "(árvore vazia)";
        StringBuilder sb = new StringBuilder();
        representarRecursivo(raiz, "", true, sb);
        return sb.toString();
    }

    private void representarRecursivo(No no, String prefixo, boolean ultimo, StringBuilder sb) {
        if (no == null) return;
        sb.append(prefixo).append(ultimo ? "└── " : "├── ")
          .append(no.produto.getCodigo()).append(" - ").append(no.produto.getNome()).append('\n');
        boolean temEsquerda = no.esquerda != null;
        boolean temDireita = no.direita != null;
        if (temEsquerda) representarRecursivo(no.esquerda, prefixo + (ultimo ? "    " : "│   "), !temDireita, sb);
        if (temDireita) representarRecursivo(no.direita, prefixo + (ultimo ? "    " : "│   "), true, sb);
    }

    /** Dados públicos e somente de leitura para desenhar a árvore na interface. */
    public static class NoVisual {
        public final int codigo;
        public final String nome;
        public final Integer codigoPai;
        public final int profundidade;
        public final int ordemEmOrdem;

        public NoVisual(int codigo, String nome, Integer codigoPai, int profundidade, int ordemEmOrdem) {
            this.codigo = codigo;
            this.nome = nome;
            this.codigoPai = codigoPai;
            this.profundidade = profundidade;
            this.ordemEmOrdem = ordemEmOrdem;
        }
    }

    public List<NoVisual> obterNosVisualizacao() {
        List<NoVisual> nos = new ArrayList<>();
        int[] posicao = {0};
        coletarNos(raiz, null, 0, nos, posicao);
        return nos;
    }

    private void coletarNos(No no, Integer codigoPai, int profundidade,
                            List<NoVisual> nos, int[] posicao) {
        if (no == null) return;
        coletarNos(no.esquerda, no.produto.getCodigo(), profundidade + 1, nos, posicao);
        nos.add(new NoVisual(no.produto.getCodigo(), no.produto.getNome(),
                codigoPai, profundidade, posicao[0]++));
        coletarNos(no.direita, no.produto.getCodigo(), profundidade + 1, nos, posicao);
    }

}
