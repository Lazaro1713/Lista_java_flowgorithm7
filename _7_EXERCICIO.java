package lista7_flowgorithm;

import java.util.Scanner;

public class _7_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int senha;
        System.out.println("Digite sua senha: ");

        do {
            senha = sc.nextInt();
            if (senha == 1234) {
                System.out.println("Senha correta, acesso permitido");
            } else System.out.println("Senha incorreta, insira novamente:");
        } while (senha != 1234);
        sc.close();
    }
}
