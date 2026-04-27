package lista6_flowgorithm;

import java.util.Scanner;

public class _5_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soma, dobro, n;
        int cont = 0;

        System.out.println("Digite um número e irei informar o dobro dele, pra encerrar digite o 0");
        n = 0;
        soma = n;
        do {
            n = sc.nextInt();
            if (n > 0) {
                soma = soma + n;
                cont = cont + 1;
                System.out.println("Digite o número novamente: ");

            }
        } while (n > 0);
        dobro = soma * 2;
        System.out.println("O dobro dos números é: " + dobro);
        sc.close();
    }
}
