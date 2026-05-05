import java.util.Scanner;

public class _10_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int quantProdut, mediaProdut;
        int somaProdut = 0;
        int cont = 0;

        do {
            System.out.println("Informe a quantidade de peças produzidas do " + cont + "° turno:");
            quantProdut = sc.nextInt();
            somaProdut = somaProdut + quantProdut;
            cont++;
        } while (cont <= 5);
        mediaProdut = somaProdut / 5;
        System.out.println("A media dos 5 turno é: " + mediaProdut);
        sc.close();
    }
}
