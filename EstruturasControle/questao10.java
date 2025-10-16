import java.util.Scanner;

public class questao10 {
    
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
        int somaPares = 0;
        int somaPrimos = 0;
        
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
            
            if (numero % 2 == 0) {
                somaPares += numero;
            }
            
            if (isPrimo(numero)) {
                somaPrimos += numero;
            }
        }

        System.out.println("Soma dos números pares: " + somaPares);
        System.out.println("Soma dos números primos: " + somaPrimos);
    }
}