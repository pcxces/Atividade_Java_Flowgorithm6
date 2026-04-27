package lista6_flowgorithm;

import java.util.Scanner;

public class _16_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, cont = 0;
        do {
            System.out.println("Digite um número (0 para parar)");
            num = sc.nextInt();
            if ((num > 10) && (num < 50)) {
                cont = (cont + 1);
            }
        } while (num != 0);
        {
        }
        System.out.println("A quantidade de numeros maiores que 10 e menores que 50 são de: " + cont);
        sc.close();
    }
}
