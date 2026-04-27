package lista6_flowgorithm;

import java.util.Scanner;

public class _1_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double n1, nl;
        double n10;
        n1 = 0;
        nl = n1;
        System.out.println("Insira um numero limite");
        n10 = sc.nextInt();
        do {
            System.out.println("Insira numero para somar");
            n1 = sc.nextInt();
            nl = n1 + nl;

        } while (nl < n10);
        System.out.println(nl);
        sc.close();


    }
}

