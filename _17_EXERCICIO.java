import java.util.Scanner;

public class _17_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int dia;
        System.out.println("Informe o dia da manutenção(1 - 31): ");

        do {
            dia = sc.nextInt();

            if (dia < 1 || dia > 31) {
                System.out.println("Dia invalido, insira novamente: ");
            }

        } while (dia < 1 || dia > 31);
        System.out.println("Dia registrado: " + dia);
        sc.close();
    }
}
