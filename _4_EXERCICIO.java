package lista6_flowgorithm;

import java.util.Scanner;

public class _4_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cont = 0, soma, n, media;

        System.out.println("Digite numeros, para encerrar digite um valor negativo");
        n = 0;
        soma = n;
        do {
            n = sc.nextInt();
            if (n > 0) {
                soma = soma + n;
                cont = cont + 1;
                System.out.println("Digite novamente");
            }

        } while (n > 0);
        media = soma / cont;
        System.out.println("Media dos numeros positivos:" + media);
        sc.close();


    }
}
