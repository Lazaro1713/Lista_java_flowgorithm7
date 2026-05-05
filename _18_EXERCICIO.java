import java.util.Scanner;

public class _18_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int lance;
        System.out.println("Informe o seu lance: ");

        do {
            lance = sc.nextInt();

            if (lance < 50){
            System.out.println("Lance Baixo! Insira novamente o lance: ");
            }
        } while (lance < 50);
        System.out.println("Lance Valido!");
        sc.close();
    }
}
