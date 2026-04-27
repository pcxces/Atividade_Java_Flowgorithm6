package lista6_flowgorithm;

import java.util.Scanner;

public class _13_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cont = 0,soma = 0,media = 0,n;

        System.out.println("Digite um número e insira o 0 para parar");

        do {
            n = sc.nextInt();
            cont = (cont+1);
            soma = (soma + n);
            media = soma/cont;
            }  while (n > 0);
        System.out.println("A quantidade de números digitados é: " +cont);
        System.out.println("A soma total dos números é: " +soma);
        System.out.println("A média total dos números é: " +media);
        sc.close();
        }
    }
