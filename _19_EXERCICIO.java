package lista6_flowgorithm;

import java.util.Scanner;

public class _19_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n,soma,cont;
        soma=0;
        cont=0;
        System.out.println("Digite um número e insira o 0 para parar");
        do {
            n = sc.nextInt();
            if (n>100){
                soma=soma+n;
                cont=cont+1;
            }
        } while (n!=0);
        System.out.println("Média: " +(soma/cont));
    }
}
