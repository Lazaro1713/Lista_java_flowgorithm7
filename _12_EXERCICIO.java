import java.util.Scanner;

public class _12_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int quantParts;
        int quantDef = 0;
        int cont = 1;

        do {
            System.out.println("Informe o status da " + cont + "° peça: ");
            System.out.println("1. OK");
            System.out.println("2. DEFEITO");
            quantParts = sc.nextInt();
            cont++;
            if (quantParts == 2) {
                quantDef++;
            }
        } while (quantDef <= 5);
        System.out.println("Quantidade de defeito ultrapassado de 5");
        System.out.println("Total de defeitos: " + quantDef);
        sc.close();
    }
}
