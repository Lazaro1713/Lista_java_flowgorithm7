import java.util.Scanner;

public class _15_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int horasMissao;
        int horasTotal = 0;
        int cont = 1;

        do {
            System.out.println("Informe a quantidade de horas de voo do " + cont + "° drone:");
            horasMissao = sc.nextInt();
            cont++;
            horasTotal = horasTotal + horasMissao;

        } while (horasTotal < 20);
        System.out.println("O voo passou das 20h. O drone precisa de manutenção");
        System.out.println("Horas registradas: " + horasTotal);
        sc.close();
    }
}
