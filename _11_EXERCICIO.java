import java.util.Scanner;

public class _11_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int quantKwh;
        int somakwh = 0;

        do {
            System.out.println("Informa o consumo em KWh de uma máquina: ");
            quantKwh = sc.nextInt();
            if (quantKwh <= 500) {
                somakwh = somakwh + quantKwh;
                System.out.println("Soma parcial: " + somakwh);
            }
        } while (quantKwh <= 500);
        System.out.println("A soma final dos valores é: " + somakwh);
        sc.close();
    }
}
