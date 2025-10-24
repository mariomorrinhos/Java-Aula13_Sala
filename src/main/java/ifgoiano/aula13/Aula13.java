// Aula13.java
package ifgoiano.aula13;

/**
 * Classe principal para testar a ListaDuplamenteEncadeada
 * seguindo os passos dos slides.
 * @author Mario Henrique
 */
public class Aula13 {

    public static void main(String[] args) {
        
        ListaDuplamenteEncadeada lista = new ListaDuplamenteEncadeada();
        System.out.println("--- Iniciando Testes da Lista Duplamente Encadeada ---");

        // Passo 1 (Screenshot_1.png)
        lista.adiciona("Homer");
        lista.adiciona("Marge");
        System.out.println("1) Adiciona Homer e Marge: " + lista);

        // Passo 2
        lista.esvazia();
        System.out.println("2) Esvazia a lista: " + lista);

        // Passo 3
        lista.adiciona("Homer");
        lista.adiciona(0, "Bart");
        lista.adiciona(1, "Moll"); // Nos slides está "Moll"
        System.out.println("3) Adiciona Homer, Bart(pos 0), Moll(pos 1): " + lista);

        // Passo 4
        lista.esvazia();
        System.out.println("4) Esvazia a lista: " + lista);

        // Passo 5 (Screenshot_2.png)
        lista.adiciona("Homer");
        lista.adiciona("Bart");
        lista.adicionaNoComeco("Lisa");
        System.out.println("5) Adiciona Homer, Bart, Lisa(começo): " + lista + " (Tamanho: " + lista.getTamanho() + ")");

        // Passo 6
        lista.esvazia();
        System.out.println("6) Esvazia a lista: " + lista);

        // Passo 7
        lista.adiciona("Homer");
        lista.adiciona("Maggie");
        lista.adiciona(0, "Bart");
        lista.adiciona(1, "Marge");
        System.out.println("7) Adiciona Homer, Maggie, Bart(pos 0), Marge(pos 1): " + lista);
        System.out.println("   Verifica se Lisa está na lista: " + lista.contem("Lisa"));

        // Passo 8
        lista.esvazia();
        System.out.println("8) Esvazia a lista: " + lista);
        
        // Passo 9 (Screenshot_3.png)
        lista.adiciona("Homer");
        lista.adiciona("Bart");
        System.out.println("9) Adiciona Homer e Bart: " + lista + " (Tamanho: " + lista.getTamanho() + ")");

        // Passo 10
        System.out.println("10) Verificações:");
        System.out.println("    Contém Marge? " + lista.contem("Marge"));
        System.out.println("    Contém Homer? " + lista.contem("Homer"));
        System.out.println("    Contém Bart? " + lista.contem("Bart"));
        System.out.println("    Contém Maggie? " + lista.contem("Maggie"));
        System.out.println("    Resultado: " + lista + " (Tamanho: " + lista.getTamanho() + ")");

        // Passo 11
        lista.esvazia();
        System.out.println("11) Esvazia a lista: " + lista);

        // Passo 12
        lista.adicionaNoComeco("Homer");
        lista.adicionaNoComeco("Bart");
        lista.adiciona("Marge");
        lista.adiciona(1, "Maggie");
        lista.adicionaNoComeco("Ned Flanders");
        lista.adiciona("Sr. Burns"); // Adiciona no final
        System.out.println("12) Adições complexas: " + lista);
        // Lista Esperada: [Ned Flanders, Bart, Maggie, Homer, Marge, Sr. Burns]

        // Passo 13
        lista.removeDoFim();
        System.out.println("13) Remove do fim: " + lista);
        // Lista Esperada: [Ned Flanders, Bart, Maggie, Homer, Marge]

        // Passo 14 (Screenshot_4.png)
        lista.remove(1); // Remove "Bart"
        System.out.println("14) Remove da posição 1: " + lista + " (Tamanho: " + lista.getTamanho() + ")");
        // Lista Esperada: [Ned Flanders, Maggie, Homer, Marge]

        // Passo 15
        System.out.println("15) Verificações:");
        System.out.println("    Contém Marge? " + lista.contem("Marge"));
        System.out.println("    Contém Homer? " + lista.contem("Homer"));
        System.out.println("    Contém Bart? " + lista.contem("Bart"));
        System.out.println("    Contém Maggie? " + lista.contem("Maggie"));
        System.out.println("    Resultado: " + lista + " (Tamanho: " + lista.getTamanho() + ")");

        // Passo 16
        lista.removeDoComeco(); // Remove "Ned Flanders"
        System.out.println("16) Remove do começo: " + lista + " (Tamanho: " + lista.getTamanho() + ")");
        // Lista Esperada: [Maggie, Homer, Marge]

        // Passo 17
        System.out.println("17) Verificações:");
        System.out.println("    Contém Marge? " + lista.contem("Marge"));
        System.out.println("    Contém Homer? " + lista.contem("Homer"));
        System.out.println("    Contém Bart? " + lista.contem("Bart"));
        System.out.println("    Contém Maggie? " + lista.contem("Maggie"));
        System.out.println("    Resultado: " + lista + " (Tamanho: " + lista.getTamanho() + ")");
        
        // Passo 18
        lista.esvazia();
        System.out.println("18) Esvazia a lista: " + lista);
        
        System.out.println("\n--- Testes Concluídos ---");
    }
}