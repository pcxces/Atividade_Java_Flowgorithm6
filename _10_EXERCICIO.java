package lista6_flowgorithm;

import java.util.Scanner;

public class _10_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int impar = 0, par = 0;

        System.out.println("Digite os números e insira 0 para parar: ");

        do {
            n = sc.nextInt();
            if (n > 0) {
                if (n %2 == 0) {
                   par=par + n;
                } else {
                   impar=impar + n;
                }
            }
        } while (n > 0);
        System.out.println("A soma dos números impares são: " +impar);
        System.out.println("A soma dos números pares são: " +par);
        sc.close();
    }
}
