package lista6_flowgorithm;

import java.util.Scanner;

public class _6_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int maior, menor, n;

        System.out.println("Digite um número (0 para parar)");
        n = sc.nextInt();
        maior = n;
        menor = n;

        if (n != 0) {
            do {
                if (n > maior) {
                    maior = n;
                } else if (n < menor) {
                    menor = n;
                }
                n = sc.nextInt();
            } while (n != 0);
            System.out.println("O maior número é: " + maior);
            System.out.println("O menor número é: " + menor);
        }


    }
}
