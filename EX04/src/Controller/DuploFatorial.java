package Controller;

public class DuploFatorial {

    // Construtor
    public DuploFatorial() {
        // Instancia a classe
    }

    public long fatorialDuplo(int n) {

        /*
         * Quando n for igual a 1,
         * pois 1!! = 1
         */
        if (n == 1) {
            return 1;
        }

        /*
         * n!! = n * (n - 2)!!
         */
        return n * fatorialDuplo(n - 2);
    }
}