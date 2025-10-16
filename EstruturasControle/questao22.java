import java.util.Scanner;

public class questao22 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        double somaAltura = 0.0;
        int contPessoas = 0;
        
        while (true) {
            int idade = 0;
            double altura = 0.0;
            boolean entradaValida = false;
            
            try {
                idade = scanner.nextInt();
                
                if (idade <= 0) {
                    break;
                }
                
                altura = scanner.nextDouble();
                
                if (altura <= 0) {
                    continue;
                }
                
                entradaValida = true;
            } catch (java.util.InputMismatchException e) {
                scanner.next();
                continue;
            }
            
            if (entradaValida && idade > 50) {
                somaAltura += altura;
                contPessoas++;
            }
        }
        
        double mediaAltura = 0.0;
        if (contPessoas > 0) {
            mediaAltura = somaAltura / contPessoas;
        }
        
        System.out.printf("Média das alturas de pessoas com mais de 50 anos: %.2f m\n", mediaAltura);
    }
}