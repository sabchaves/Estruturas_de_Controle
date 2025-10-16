import java.util.Scanner;

public class questao4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int numero;
        while (true) {
            try {
                numero = scanner.nextInt();
                break;
            } catch (java.util.InputMismatchException e) {
                scanner.next();
            }
        }
        
        for (int i = 0; i <= 10; i++) {
            int resultado = numero * i;
            System.out.printf("%d x %d = %d\n", numero, i, resultado);
        }
    }
}