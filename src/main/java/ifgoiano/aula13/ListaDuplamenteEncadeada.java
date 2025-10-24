// ListaDuplamenteEncadeada.java
package ifgoiano.aula13;

/**
 * Implementa a estrutura de dados Lista Duplamente Encadeada.
 * @author Mario Henrique
 */
public class ListaDuplamenteEncadeada {

    private NoDuplo cabeca; // Início da lista
    private NoDuplo cauda;  // Fim da lista
    private int tamanho;

    public ListaDuplamenteEncadeada() {
        this.cabeca = null;
        this.cauda = null;
        this.tamanho = 0;
    }

    // --- Métodos Utilitários ---
    
    public int getTamanho() {
        return this.tamanho;
    }

    public boolean estaVazia() {
        return this.tamanho == 0;
    }

    /**
     * Esvazia a lista (Passos 2, 4, 6, 8, 11, 18)
     */
    public void esvazia() {
        this.cabeca = null;
        this.cauda = null;
        this.tamanho = 0;
    }

    /**
     * Método auxiliar para pegar o nó em uma posição específica.
     * Otimizado para listas duplas: busca do início ou do fim.
     */
    private NoDuplo pegaNo(int posicao) {
        // Validação (deve ser chamada apenas por métodos que já validaram)
        if (posicao < 0 || posicao >= this.tamanho) {
            throw new IndexOutOfBoundsException("Posição inválida: " + posicao);
        }

        // Otimização: Se a posição está na primeira metade, busca do início
        if (posicao < this.tamanho / 2) {
            NoDuplo atual = this.cabeca;
            for (int i = 0; i < posicao; i++) {
                atual = atual.getProximo();
            }
            return atual;
        } 
        // Senão, busca da cauda (mais rápido)
        else {
            NoDuplo atual = this.cauda;
            for (int i = this.tamanho - 1; i > posicao; i--) {
                atual = atual.getAnterior();
            }
            return atual;
        }
    }

    // --- Métodos de Adição ---

    /**
     * Adiciona no final da lista (Passos 1, 5, 7, 9, 12)
     */
    public void adiciona(String elemento) {
        NoDuplo novo = new NoDuplo(elemento);
        if (this.estaVazia()) {
            this.cabeca = novo;
            this.cauda = novo;
        } else {
            this.cauda.setProximo(novo);
            novo.setAnterior(this.cauda);
            this.cauda = novo;
        }
        this.tamanho++;
    }

    /**
     * Adiciona no começo da lista (Passos 5, 12)
     */
    public void adicionaNoComeco(String elemento) {
        NoDuplo novo = new NoDuplo(elemento);
        if (this.estaVazia()) {
            this.cabeca = novo;
            this.cauda = novo;
        } else {
            this.cabeca.setAnterior(novo);
            novo.setProximo(this.cabeca);
            this.cabeca = novo;
        }
        this.tamanho++;
    }

    /**
     * Adiciona em uma posição específica (Passos 3, 7, 12)
     */
    public void adiciona(int posicao, String elemento) {
        // Validação da posição
        if (posicao < 0 || posicao > this.tamanho) {
            System.err.println("Erro: Posição " + posicao + " é inválida para inserção.");
            return;
        }

        if (posicao == 0) {
            this.adicionaNoComeco(elemento);
        } else if (posicao == this.tamanho) {
            this.adiciona(elemento); // Adiciona no fim
        } else {
            // Insere no meio
            NoDuplo novo = new NoDuplo(elemento);
            NoDuplo proximoNo = this.pegaNo(posicao);
            NoDuplo noAnterior = proximoNo.getAnterior();

            // Liga o novo nó
            novo.setAnterior(noAnterior);
            novo.setProximo(proximoNo);

            // Religa os vizinhos
            noAnterior.setProximo(novo);
            proximoNo.setAnterior(novo);
            
            this.tamanho++;
        }
    }

    // --- Métodos de Remoção ---

    /**
     * Remove do começo da lista (Passo 16)
     */
    public String removeDoComeco() {
        if (this.estaVazia()) {
            System.err.println("Erro: Lista vazia.");
            return null;
        }
        String elementoRemovido = this.cabeca.getElemento();
        if (this.tamanho == 1) {
            this.esvazia();
        } else {
            this.cabeca = this.cabeca.getProximo();
            this.cabeca.setAnterior(null);
            this.tamanho--;
        }
        return elementoRemovido;
    }

    /**
     * Remove do fim da lista (Passo 13)
     */
    public String removeDoFim() {
        if (this.estaVazia()) {
            System.err.println("Erro: Lista vazia.");
            return null;
        }
        String elementoRemovido = this.cauda.getElemento();
        if (this.tamanho == 1) {
            this.esvazia();
        } else {
            this.cauda = this.cauda.getAnterior();
            this.cauda.setProximo(null);
            this.tamanho--;
        }
        return elementoRemovido;
    }

    /**
     * Remove de uma posição específica (Passo 14)
     */
    public String remove(int posicao) {
        if (posicao < 0 || posicao >= this.tamanho) {
            System.err.println("Erro: Posição " + posicao + " é inválida para remoção.");
            return null;
        }
        
        if (posicao == 0) {
            return this.removeDoComeco();
        }
        if (posicao == this.tamanho - 1) {
            return this.removeDoFim();
        }

        // Remove do meio
        NoDuplo noRemovido = this.pegaNo(posicao);
        NoDuplo noAnterior = noRemovido.getAnterior();
        NoDuplo proximoNo = noRemovido.getProximo();

        // Religa os vizinhos
        noAnterior.setProximo(proximoNo);
        proximoNo.setAnterior(noAnterior);
        
        this.tamanho--;
        return noRemovido.getElemento();
    }

    // --- Métodos de Busca e Impressão ---

    /**
     * Verifica se um elemento está na lista (Passos 7, 10, 15, 17)
     */
    public boolean contem(String elemento) {
        NoDuplo atual = this.cabeca;
        while (atual != null) {
            if (atual.getElemento().equals(elemento)) {
                return true;
            }
            atual = atual.getProximo();
        }
        return false;
    }

    /**
     * Imprime a lista (Passos 1, 2, 3, 5, 6, 7, ...)
     */
    @Override
    public String toString() {
        if (this.estaVazia()) {
            return "[]";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        
        NoDuplo atual = this.cabeca;
        while (atual != null) {
            sb.append(atual.getElemento());
            if (atual.getProximo() != null) {
                sb.append(", ");
            }
            atual = atual.getProximo();
        }
        sb.append("]");
        return sb.toString();
    }
}