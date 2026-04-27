package lista6_flowgorithm;

import java.util.Scanner;

public class _12_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int div,n,cont;

        System.out.println("Digite um número:");
        n = sc.nextInt();
        div=n;
        cont=0;
        do {
            div = div/2;
           cont=cont+1;
            System.out.println(div);
        }while(div>1);
        System.out.println(cont);
        sc.close();



    }
}
