import java.util.Scanner;

public class questao16 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int somaIdades = 0;
        int contIdades = 0;
        
        while (true) {
            int idade = -1;
            try {
                idade = scanner.nextInt();
                
                if (idade == 0) {
                    break;
                }
                
                if (idade > 0) {
                    somaIdades += idade;
                    contIdades++;
                }
            } catch (java.util.InputMismatchException e) {
                scanner.next();
            }
        }
        
        double media = 0.0;
        if (contIdades > 0) {
            media = (double) somaIdades / contIdades;
        }

        System.out.printf("Média das idades: %.2f\n", media);
    }
}