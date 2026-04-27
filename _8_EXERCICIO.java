package lista6_flowgorithm;

import javax.script.ScriptContext;
import java.util.Scanner;

public class _8_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int cont = 0;

    System.out.println("Informe um número: ");
    System.out.println("(Insira 0 para parar)");

    do {
        n = sc.nextInt();
        if (n > 0 && n %5 == 0) {
            cont++;
            }
        } while (n > 0);
        System.out.println("Quantidade de números multiplos 5 são: " +cont);
        sc.close();
    }
}
