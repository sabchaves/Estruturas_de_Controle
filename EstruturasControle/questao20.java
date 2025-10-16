import java.util.Scanner;

public class questao20 {
    
    public static void mediaAritmetica(Scanner scanner) {
        try {
            double n1 = scanner.nextDouble();
            double n2 = scanner.nextDouble();
            
            double media = (n1 + n2) / 2.0;
            System.out.printf("Média Aritmética: %.2f\n", media);
        } catch (java.util.InputMismatchException e) {
            scanner.nextLine();
        }
    }
    
    public static void mediaPonderada(Scanner scanner) {
        try {
            double n1 = scanner.nextDouble();
            double p1 = scanner.nextDouble();
            
            double n2 = scanner.nextDouble();
            double p2 = scanner.nextDouble();
            
            double n3 = scanner.nextDouble();
            double p3 = scanner.nextDouble();
            
            double somaNotasPeso = (n1 * p1) + (n2 * p2) + (n3 * p3);
            double somaPesos = p1 + p2 + p3;
            
            if (somaPesos > 0) {
                double media = somaNotasPeso / somaPesos;
                System.out.printf("Média Ponderada: %.2f\n", media);
            } else {
                System.out.println("A soma dos pesos deve ser maior que zero.");
            }
        } catch (java.util.InputMismatchException e) {
            scanner.nextLine();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;
        
        while (opcao != 3) {
            try {
                opcao = scanner.nextInt();
                
                switch (opcao) {
                    case 1:
                        mediaAritmetica(scanner);
                        break;
                    case 2:
                        mediaPonderada(scanner);
                        break;
                    case 3:
                        System.out.println("Programa encerrado.");
                        break;
                    default:
                        break;
                }
            } catch (java.util.InputMismatchException e) {
                scanner.next();
            }
        }
    }
}