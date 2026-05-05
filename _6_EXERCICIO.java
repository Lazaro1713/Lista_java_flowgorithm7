package lista7_flowgorithm;

import java.sql.SQLOutput;
import java.util.Scanner;

public class _6_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String  u;

        System.out.println("Informe nome de usuario.");
        u = sc.next();

        do {
            System.out.println("Usuario incorreto, informe novamente.");
            u = sc.next();

        }while(!u.equals("ADMIN"));
        System.out.println("Usuario correto, acesso liberado");
        sc.close();

    }
}
