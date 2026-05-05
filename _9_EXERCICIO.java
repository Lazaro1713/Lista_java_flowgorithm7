import java.util.Scanner;

public class _9_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String cracha;

        do {
            System.out.println("Informe seu crachá com SENAI- ");
            cracha = sc.nextLine();
            if (!cracha.startsWith("SENAI-") || cracha.length() <= 6) {
                System.out.println("ERRO! Tem que começar com o SENAI- seguido de algo. Ex: SENAI-1234");
            }
        } while (!cracha.startsWith("SENAI-") || cracha.length() <= 6);
        System.out.println("Crachá " + cracha + " valido! Liberado.");
        sc.close();
    }
}
