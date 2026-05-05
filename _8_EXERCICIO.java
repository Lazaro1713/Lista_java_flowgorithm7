package lista7_flowgorithm;

import java.util.Scanner;

public class _8_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int button;

        System.out.println("Informe seu status: ");
        System.out.println("(0 = OK)");
        System.out.println("(1 = EMERGENCIA)");

        do {
            button = sc.nextByte();
            if (button == 0) {
                System.out.println("Laço encerrado");
            } if (button == 1) {
                System.out.println("Operação normal");
            } if (button < 0) {
                System.out.println("Botão abaixo do normal, insira novamente: ");
            } if (button > 1) {
                System.out.println("Botão acima do normal, insira novamente: ");
            }
        } while (button > 0);
    }
}
