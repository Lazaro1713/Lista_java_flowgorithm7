import java.util.Scanner;

public class _13_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cont = 1;
        double tempoLigada, tempoProduzindo, disponibilidade;
        double somaDisponibilidade = 0;

        do {
            System.out.println("=== MÁQUINA " + cont + " ===");
            System.out.println("Informe o tempo total da máquina ligada (min): ");
            tempoLigada = sc.nextDouble();
            System.out.println("Informe o tempo produzindo (min): ");
            tempoProduzindo = sc.nextDouble();

            disponibilidade = (tempoProduzindo / tempoLigada) * 100;
            somaDisponibilidade = somaDisponibilidade + disponibilidade;

            System.out.printf("Disponibilidade da máquina %d: %.2f%%\n\n", cont, disponibilidade);
            cont++;

        } while (cont <= 3);

        double mediaOEE = somaDisponibilidade / 3.0;
        System.out.printf("Média de disponibilidade das 3 máquinas: %.2f%%", mediaOEE);
        sc.close();
    }
}
