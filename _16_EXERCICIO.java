import java.util.Scanner;

public class _16_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int estoque = 100;
        int cont = 1;
        int quantUsada;

        do {
            System.out.println("Informe a quantidade usada no " + cont + "° ciclo: ");
            quantUsada = sc.nextInt();
            estoque = estoque - quantUsada;

            System.out.println("Estoque restante: " + estoque);
            cont++;

        } while (estoque >= 10);
        System.out.println("ATENÇÃO! Estoque baixo");
        System.out.println("Restam apenas " + estoque + " unidades. ");
        System.out.println("Total de ciclos realizados: " + (cont - 1));
        sc.close();
    }
}
