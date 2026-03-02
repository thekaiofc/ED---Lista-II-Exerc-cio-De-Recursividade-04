package View;

import java.util.Scanner;
import Controller.DuploFatorial;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;

        // Validação fora da função recursiva
        do {
            System.out.print("Digite um número inteiro positivo ímpar: ");
            n = sc.nextInt();

            if (n <= 0 || n % 2 == 0) {
                System.out.println("Valor inválido! Deve ser positivo e ímpar.");
            }

        } while (n <= 0 || n % 2 == 0);

        DuploFatorial controller = new DuploFatorial();

        long resultado = controller.fatorialDuplo(n);

        System.out.println("O fatorial duplo de " + n + " é: " + resultado);

        sc.close();
    }
}