package lista6_flowgorithm;

import java.util.Scanner;

public class _18_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        int cont = 0, maiores = 0, menores = 0;
        do {
            System.out.println("Escreva um número:");
            num = sc.nextInt();
            if (num > 50) {
                maiores = (maiores + 1);
            } else if (num < 20) {
                menores = (menores + 1);

            }
            cont = (cont + 1);
        }
        while (cont < 10);
        System.out.println("A quantidade de números maiores que 50 são: " + maiores);
        System.out.println("A quantidade de números menores que 20 são: " + menores);
        sc.close();
    }

}
