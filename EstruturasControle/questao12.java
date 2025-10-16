import java.util.Scanner;

public class questao12 {

    private static boolean isPrimo(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int NUM_TOTAL = 10;
        int contPrimos = 0;
        
        for (int i = 1; i <= NUM_TOTAL; i++) {
            int numero = 0;
            boolean entradaValida = false;
            
            while (!entradaValida) {
                try {
                    numero = scanner.nextInt();
                    entradaValida = true;
                } catch (java.util.InputMismatchException e) {
                    scanner.next();
                }
            }
            
            if (isPrimo(numero)) {
                contPrimos++;
            }
        }

        System.out.println("Quantidade de números primos digitados: " + contPrimos);
    }
}