import java.util.Scanner;

public class questao8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int NUM_PESSOAS = 6;
        int contIdadePeso = 0;
        
        double somaIdadeAltura = 0.0;
        int contAlturaMenor1_50 = 0;
        
        int contOlhosAzuis = 0;
        int contRuivasNaoAzuis = 0;
        
        for (int i = 1; i <= NUM_PESSOAS; i++) {
            int idade = 0;
            double peso = 0;
            double altura = 0;
            String olhos = "";
            String cabelos = "";
            boolean entradaValida = false;
            
            while (!entradaValida) {
                try {
                    idade = scanner.nextInt();
                    peso = scanner.nextDouble();
                    altura = scanner.nextDouble();
                    olhos = scanner.next().toUpperCase();
                    cabelos = scanner.next().toUpperCase();

                    if ((!olhos.matches("[APVC]") || !cabelos.matches("[PCLR]")) || idade < 0 || peso <= 0 || altura <= 0) {
                        continue;
                    } else {
                        entradaValida = true;
                    }
                } catch (java.util.InputMismatchException e) {
                    scanner.next();
                }
            }

            if (idade > 50 && peso < 60) {
                contIdadePeso++;
            }
            
            if (altura < 1.50) {
                somaIdadeAltura += idade;
                contAlturaMenor1_50++;
            }
            
            if (olhos.equals("A")) {
                contOlhosAzuis++;
            }
            
            if (cabelos.equals("R") && !olhos.equals("A")) {
                contRuivasNaoAzuis++;
            }
        }
        
        double mediaIdadeAltura = 0.0;
        if (contAlturaMenor1_50 > 0) {
            mediaIdadeAltura = somaIdadeAltura / contAlturaMenor1_50;
        }

        double percOlhosAzuis = (double) contOlhosAzuis / NUM_PESSOAS * 100;

        System.out.println("1. Pessoas com Idade > 50 e Peso < 60 kg: " + contIdadePeso);
        System.out.printf("2. Média das idades (Altura < 1,50 m): %.2f anos\n", mediaIdadeAltura);
        System.out.printf("3. Porcentagem de pessoas com olhos azuis: %.2f%%\n", percOlhosAzuis);
        System.out.println("4. Pessoas ruivas que NÃO possuem olhos azuis: " + contRuivasNaoAzuis);
    }
}