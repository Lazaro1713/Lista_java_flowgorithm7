import java.util.Scanner;

public class _14_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cont = 1;
        int guardBox = 0;
        int quantCaixas;

        do {
            System.out.println("Informe o peso da " + cont + "° caixa: ");
            quantCaixas = sc.nextInt();
            cont++;
            guardBox = guardBox + quantCaixas;

        } while (quantCaixas < 1000);
        System.out.println("O peso das caixas ultrapassou o veículo autônomo de 1000kg");
        System.out.println("Peso das caixas: " + guardBox);
        sc.close();
    }
}
