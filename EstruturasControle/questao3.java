import java.util.Scanner;

public class questao3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int NUM_PESSOAS = 8;
        int[] contadoresFaixa = new int[5]; 
        
        for (int i = 1; i <= NUM_PESSOAS; i++) {
            int idade = -1;
            while (idade < 0) {
                try {
                    idade = scanner.nextInt();
                    if (idade < 0) {
                        System.out.println("Idade deve ser positiva.");
                    }
                } catch (java.util.InputMismatchException e) {
                    System.out.println("Entrada inválida.");
                    scanner.next();
                }
            }

            if (idade <= 15) { 
                contadoresFaixa[0]++;
            } else if (idade <= 30) { 
                contadoresFaixa[1]++;
            } else if (idade <= 45) { 
                contadoresFaixa[2]++;
            } else if (idade <= 60) { 
                contadoresFaixa[3]++;
            } else { 
                contadoresFaixa[4]++;
            }
        }

        System.out.println("Quantidade de pessoas por faixa etária:");
        System.out.println("1ª Faixa (Até 15 anos): " + contadoresFaixa[0]);
        System.out.println("2ª Faixa (16 a 30 anos): " + contadoresFaixa[1]);
        System.out.println("3ª Faixa (31 a 45 anos): " + contadoresFaixa[2]);
        System.out.println("4ª Faixa (46 a 60 anos): " + contadoresFaixa[3]);
        System.out.println("5ª Faixa (Acima de 60 anos): " + contadoresFaixa[4]);

        double percPrimeiraFaixa = (double) contadoresFaixa[0] / NUM_PESSOAS * 100;
        System.out.printf("Porcentagem na 1ª Faixa: %.2f%%\n", percPrimeiraFaixa);
        
        double percUltimaFaixa = (double) contadoresFaixa[4] / NUM_PESSOAS * 100;
        System.out.printf("Porcentagem na Última Faixa: %.2f%%\n", percUltimaFaixa);
    }
}