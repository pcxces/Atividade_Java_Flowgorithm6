package lista6_flowgorithm;

import java.util.Scanner;

public class _17_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, soma;
        System.out.println("Digite um número e insira o 0 para parar");
        soma = 0;

        do {
            n = sc.nextInt();
            if (n % 2 == 0) {
                soma = soma + n;
            }
            System.out.println("Digite novamente:");
        } while (n != 0);
        System.out.println("soma dos pares: " + soma);
        sc.close();
    }
}
