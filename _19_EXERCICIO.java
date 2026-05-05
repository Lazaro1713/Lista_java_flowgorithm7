import java.util.Scanner;

public class _19_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rpm = 500;

        do {
            System.out.println("Rotação total: "+rpm+ " RPM");
            rpm = rpm +500;
        } while (rpm <= 5000);
        System.out.println("Rotação máxima atingido!");
    }
}
