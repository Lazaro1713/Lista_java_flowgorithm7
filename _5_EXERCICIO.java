package lista7_flowgorithm;

import java.util.Scanner;

public class _5_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int umi;

        umi=0;
        System.out.println("Informe o nivel de oleo no tanque.");
        umi = sc.nextInt();

        do {
            System.out.println("Ambiente inadequado, informe nova temperatura.");
            umi = sc.nextInt();

        }while(umi<40 || umi>60);
        System.out.println("Ambiente adequado");
        sc.close();
    }
}

