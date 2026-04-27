package lista6_flowgorithm;

import java.util.Scanner;

public class _9_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int cont = 0;

        System.out.println("Digite os números e insira o 0 para parar");

        do {
            n = sc.nextInt();
            if (n >= 20 && n <= 80) {
                cont++;
            }
        } while (n > 0);
        System.out.println("A quantidade de números entre 20 e 80 é: " +cont);
        sc.close();
    }
}
