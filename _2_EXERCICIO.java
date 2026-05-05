package lista7_flowgorithm;

import java.util.Scanner;

public class _2_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double n;
        do {
            n=0;
            System.out.println("Informe a pressão da caldeira:");
            n = sc.nextInt();
        }while(n<10);
        if (n >= 50 && n<80){
            System.out.println("Nivel ideal");
        }else System.out.println("Nivel acima de 10");
        sc.close();

    }

}
