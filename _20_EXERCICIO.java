import java.util.Scanner;

public class _20_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalParts = 0;
        int aprovedParts = 0;
        int rejectedParts = 0;
        int status;

        System.out.println("=== SISTEMA DE CONTROLE DE QUALIDADE ===");
        System.out.println("Digite 1 para APROVADA ou 2 para REPROVADA");

        do {
            System.out.println("Peça " + (totalParts + 1) + ": ");
            status = sc.nextInt();

            if (status == 1) {
                aprovedParts++;
                totalParts++;
                System.out.println("Aprovada! Total: " + totalParts + " /50");
            } else if (status == 2) {
                rejectedParts++;
                totalParts++;
                System.out.println("Reprovada! Total: " + totalParts + " /50");
            } else {
                System.out.println("Código inválido! Digite 1 ou 2.");
            }
        } while (totalParts < 50);

        double lossPorcentagem = (rejectedParts + 100.0) / totalParts;
        System.out.println("========= RELATÓRIO FINAL DO TURNO =========");
        System.out.println("Total de peças produzidas: " + totalParts);
        System.out.println("Peças aprovadas: " + aprovedParts);
        System.out.println("Peças reprovadas: " + rejectedParts);
        System.out.printf("Porcentagem de perda: %.2f%%\n", lossPorcentagem);
        System.out.println("============================================");

        sc.close();
    }
}
