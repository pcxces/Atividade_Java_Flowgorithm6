package lista6_flowgorithm;

import java.util.Scanner;

public class _3_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cont, n;
        System.out.println("Mande numeros, para encerrar mande 0");
        cont=0;

        do {
            n = sc.nextInt();
            if (n%3==0){
                cont = cont+n;
            }

        }while(n !=0);
        System.out.println("A soma dos numeros multiplos de 3:"  +cont);


    }
}
