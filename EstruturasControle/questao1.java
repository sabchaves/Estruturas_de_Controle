import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class questao1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        for (int i = 1; i <= 5; i++) {
            try {
                double a = scanner.nextDouble();
                double b = scanner.nextDouble();
                double c = scanner.nextDouble();
                double d = scanner.nextDouble();

                Double[] valores = {a, b, c, d};
                
                System.out.println(Arrays.toString(valores));
                
                Arrays.sort(valores);
                System.out.println(Arrays.toString(valores));
                
                Arrays.sort(valores, Collections.reverseOrder());
                System.out.println(Arrays.toString(valores));

            } catch (java.util.InputMismatchException e) {
                System.out.println("Entrada inválida.");
                scanner.next();
                i--;
            }
        }
    }
}