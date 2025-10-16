import java.util.Scanner;

public class questao9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int NUM_PESSOAS = 10;
        double somaIdade = 0.0;
        int contPesoAltura = 0;
        
        int contIdade10A30AlturaMaior1_90 = 0;
        int contAlturaMaior1_90 = 0;
        
        for (int i = 1; i <= NUM_PESSOAS; i++) {
            int idade = 0;
            double peso = 0;
            double altura = 0;
            boolean entradaValida = false;
            
            while (!entradaValida) {
                try {
                    idade = scanner.nextInt();
                    peso = scanner.nextDouble();
                    altura = scanner.nextDouble();
                    
                    if (idade < 0 || peso <= 0 || altura <= 0) {
                        continue;
                    } else {
                        entradaValida = true;
                    }
                } catch (java.util.InputMismatchException e) {
                    scanner.next();
                }
            }

            somaIdade += idade;
            
            if (peso > 90.0 && altura < 1.50) {
                contPesoAltura++;
            }
            
            if (altura > 1.90) {
                contAlturaMaior1_90++;
                if (idade >= 10 && idade <= 30) {
                    contIdade10A30AlturaMaior1_90++;
                }
            }
        }
        
        double mediaIdade = somaIdade / NUM_PESSOAS;

        double percIdade10A30AlturaMaior1_90 = 0.0;
        if (contAlturaMaior1_90 > 0) {
            percIdade10A30AlturaMaior1_90 = (double) contIdade10A30AlturaMaior1_90 / contAlturaMaior1_90 * 100;
        }

        System.out.printf("1. Média das idades: %.2f anos\n", mediaIdade);
        System.out.println("2. Pessoas com Peso > 90 kg e Altura < 1,50 m: " + contPesoAltura);
        System.out.printf("3. Porcentagem de pessoas (10-30 anos) entre as que medem > 1,90 m: %.2f%%\n", percIdade10A30AlturaMaior1_90);
    }
}
