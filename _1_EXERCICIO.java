package lista7_flowgorithm;

import java.util.Scanner;

public class _1_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double temp;
        temp=0;
        do {
            System.out.println("Informe a temperatura do ambiente:");
            temp = sc.nextInt();

        }while(temp<180);
        sc.close();

    }
    
}
