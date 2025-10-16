import java.util.Scanner;

public class questao14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int NUM_ESPECTADORES = 15;
        
        int somaIdadeOtimo = 0;
        int contOtimo = 0;
        int contRegular = 0;
        int contBom = 0;
        
        for (int i = 1; i <= NUM_ESPECTADORES; i++) {
            int idade = 0;
            int opiniao = 0;
            boolean entradaValida = false;
            
            while (!entradaValida) {
                try {
                    idade = scanner.nextInt();
                    opiniao = scanner.nextInt();
                    
                    if (idade < 0 || (opiniao < 1 || opiniao > 3)) {
                        continue;
                    } else {
                        entradaValida = true;
                    }
                } catch (java.util.InputMismatchException e) {
                    scanner.next();
                }
            }
            
            if (opiniao == 3) {
                somaIdadeOtimo += idade;
                contOtimo++;
            } else if (opiniao == 2) {
                contBom++;
            } else if (opiniao == 1) {
                contRegular++;
            }
        }
        
        double mediaIdadeOtimo = 0.0;
        if (contOtimo > 0) {
            mediaIdadeOtimo = (double) somaIdadeOtimo / contOtimo;
        }

        double percBom = (double) contBom / NUM_ESPECTADORES * 100;

        System.out.printf("Média das idades que responderam 'ótimo': %.2f anos\n", mediaIdadeOtimo);
        System.out.println("Quantidade de pessoas que responderam 'regular': " + contRegular);
        System.out.printf("Porcentagem de pessoas que responderam 'bom': %.2f%%\n", percBom);
    }
}