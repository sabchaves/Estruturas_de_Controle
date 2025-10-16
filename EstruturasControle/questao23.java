import java.util.Scanner;

public class questao23 {
    
    public static void novoSalario(Scanner scanner) {
        try {
            double salario = scanner.nextDouble();
            double reajuste = 0.0;
            
            if (salario <= 300.00) {
                reajuste = 0.50;
            } else if (salario <= 500.00) {
                reajuste = 0.40;
            } else if (salario <= 700.00) {
                reajuste = 0.30;
            } else if (salario <= 800.00) {
                reajuste = 0.20;
            } else if (salario <= 1000.00) {
                reajuste = 0.10;
            } else {
                reajuste = 0.05;
            }
            
            double novoSalario = salario * (1 + reajuste);
            System.out.printf("Novo Salário: R$%.2f\n", novoSalario);
        } catch (java.util.InputMismatchException e) {
            scanner.nextLine();
        }
    }
    
    public static void calcularFerias(Scanner scanner) {
        try {
            double salario = scanner.nextDouble();
            double valorFerias = salario + (salario / 3.0);
            System.out.printf("Valor das Férias: R$%.2f\n", valorFerias);
        } catch (java.util.InputMismatchException e) {
            scanner.nextLine();
        }
    }
    
    public static void calcularDecimoTerceiro(Scanner scanner) {
        try {
            double salario = scanner.nextDouble();
            int meses = scanner.nextInt();
            
            if (meses >= 1 && meses <= 12) {
                double decimoTerceiro = salario * meses / 12.0;
                System.out.printf("Valor do 13º Salário Proporcional: R$%.2f\n", decimoTerceiro);
            }
        } catch (java.util.InputMismatchException e) {
            scanner.nextLine();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;
        
        while (opcao != 4) {
            try {
                opcao = scanner.nextInt();
                
                switch (opcao) {
                    case 1:
                        novoSalario(scanner);
                        break;
                    case 2:
                        calcularFerias(scanner);
                        break;
                    case 3:
                        calcularDecimoTerceiro(scanner);
                        break;
                    case 4:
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
