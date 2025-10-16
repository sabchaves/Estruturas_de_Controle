import java.util.Scanner;

public class questao7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int NUM_PESSOAS = 5;
        int contIdadeSuperior50 = 0;
        
        double somaAltura10A20 = 0.0;
        int contAltura10A20 = 0;
        int contPesoInferior40 = 0;
        
        for (int i = 1; i <= NUM_PESSOAS; i++) {
            int idade = 0;
            double altura = 0;
            double peso = 0;

            try {
                idade = scanner.nextInt();
                altura = scanner.nextDouble();
                peso = scanner.nextDouble();

            } catch (java.util.InputMismatchException e) {
                scanner.next();
                i--;
                continue;
            }

            if (idade > 50) {
                contIdadeSuperior50++;
            }
            
            if (idade >= 10 && idade <= 20) {
                somaAltura10A20 += altura;
                contAltura10A20++;
            }
            
            if (peso < 40) {
                contPesoInferior40++;
            }
        }
        
        double mediaAltura10A20 = 0.0;
        if (contAltura10A20 > 0) {
            mediaAltura10A20 = somaAltura10A20 / contAltura10A20;
        }

        double percPesoInferior40 = (double) contPesoInferior40 / NUM_PESSOAS * 100;

        System.out.println("1. Pessoas com idade > 50 anos: " + contIdadeSuperior50); 
        System.out.printf("2. Média das alturas (idade 10-20 anos): %.2f m\n", mediaAltura10A20); 
        System.out.printf("3. Porcentagem de pessoas com peso < 40 kg: %.2f%%\n", percPesoInferior40);
    }
}