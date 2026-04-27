package lista6_flowgorithm;

import java.util.Scanner;

public class _2_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1,n;
        System.out.println("Mande numeros, para encerrar mande 0");
        n1 = 0;
        do {
            n = sc.nextInt();
            if (n > 10) {
                n1 = n1 + 1;
            }
        }while (n!=0);
        System.out.println("Tem " +n1+" numeros maiores que 10. ");
        sc.close();


    }
}
