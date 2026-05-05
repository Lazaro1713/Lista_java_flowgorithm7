package lista7_flowgorithm;

import java.util.Scanner;

public class _4_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int oil;

        oil=0;
        System.out.println("Informe o nivel de oleo no tanque.");
        oil = sc.nextInt();

        do {
            System.out.println("Enchendo...Informe novamente");
            oil = sc.nextInt();

        }while(oil<80);
        System.out.println("Cheio");
        sc.close();
        }
}
