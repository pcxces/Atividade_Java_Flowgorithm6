package lista6_flowgorithm;

import java.util.Scanner;

public class _11_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double n,porc,cont;

        System.out.println("Digite um valor inicial: ");
        n = sc.nextInt();
        porc=n * 0.05;
        cont=0;
        do {
            n=n + porc;
            cont=cont+1;
            System.out.println(n);
        } while (n < 1000);
        System.out.println("A quantidade de repetiçôes necessárias é: "+cont);
        sc.close();

    }
}
