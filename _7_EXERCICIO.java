package lista6_flowgorithm;

import java.util.Scanner;

public class _7_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soma, n;
        int soma_maior = 0;
        int cont = 0;

        System.out.println("Digite 8 números");
        n = 0;
        soma = n;

        do {
            n = sc.nextInt();
            soma = soma + n;
            cont = cont + 1;
            System.out.println("Digite mais um número: ");
            if (n >= 50) {
                soma_maior = soma_maior + n;
            }
        } while (n > 0 & cont < 8);
        System.out.println("A soma dos números maiores que 50 são: " + soma_maior);
    }
}
