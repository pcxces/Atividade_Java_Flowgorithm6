package lista6_flowgorithm;

import java.util.Scanner;

public class _14_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nota;

        do {
            System.out.println("Digite uma nota:");
            nota = sc.nextInt();
        } while (nota < 0 || nota > 10);
        System.out.println("A nota certa é: " +nota);
        sc.close();
    }
}
