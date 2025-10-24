// NoDuplo.java
package ifgoiano.aula13;

/**
 * Representa um Nó em uma Lista Duplamente Encadeada.
 * @author Mario Henrique
 */
public class NoDuplo {
    
    private String elemento;
    private NoDuplo proximo;
    private NoDuplo anterior;

    public NoDuplo(String elemento) {
        this.elemento = elemento;
        this.proximo = null;
        this.anterior = null;
    }
    
    // --- Getters e Setters ---

    public String getElemento() {
        return elemento;
    }

    public void setElemento(String elemento) {
        this.elemento = elemento;
    }

    public NoDuplo getProximo() {
        return proximo;
    }

    public void setProximo(NoDuplo proximo) {
        this.proximo = proximo;
    }

    public NoDuplo getAnterior() {
        return anterior;
    }

    public void setAnterior(NoDuplo anterior) {
        this.anterior = anterior;
    }
}