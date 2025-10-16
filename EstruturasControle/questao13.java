import java.util.Scanner;

public class questao13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int NUM_PESSOAS = 15;
        
        double[] somaPeso = new double[4]; 
        int[] contagem = new int[4]; 
        
        for (int i = 1; i <= NUM_PESSOAS; i++) {
            int idade = 0;
            double peso = 0;
            boolean entradaValida = false;
            
            while (!entradaValida) {
                try {
                    idade = scanner.nextInt();
                    peso = scanner.nextDouble();
                    
                    if (idade < 1 || peso <= 0) {
                        continue;
                    } else {
                        entradaValida = true;
                    }
                } catch (java.util.InputMismatchException e) {
                    scanner.next();
                }
            }

            int faixaIndex;
            if (idade >= 1 && idade <= 10) {
                faixaIndex = 0;
            } else if (idade >= 11 && idade <= 20) {
                faixaIndex = 1;
            } else if (idade >= 21 && idade <= 30) {
                faixaIndex = 2;
            } else {
                faixaIndex = 3;
            }
            
            somaPeso[faixaIndex] += peso;
            contagem[faixaIndex]++;
        }
        
        String[] faixas = {"1 a 10 anos", "11 a 20 anos", "21 a 30 anos", "Acima de 31 anos"};
        
        for (int i = 0; i < 4; i++) {
            double media = 0.0;
            if (contagem[i] > 0) {
                media = somaPeso[i] / contagem[i];
            }
            System.out.printf("Faixa %s: %.2f kg (Total de pessoas: %d)\n", faixas[i], media, contagem[i]);
        }
    }
}