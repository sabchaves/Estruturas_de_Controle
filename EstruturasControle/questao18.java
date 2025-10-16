import java.util.Scanner;

public class questao18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        double somaSalarios = 0.0;
        int contPessoas = 0;
        int maiorIdade = Integer.MIN_VALUE;
        int menorIdade = Integer.MAX_VALUE;
        int contMulheresSalarioAte200 = 0;
        
        double menorSalario = Double.MAX_VALUE;
        String dadosMenorSalario = "Nenhum dado válido.";
        
        while (true) {
            int idade = 0;
            String sexo = "";
            double salario = 0.0;
            boolean entradaValida = false;
            
            try {
                idade = scanner.nextInt();
                
                if (idade < 0) {
                    break;
                }
                
                if (idade == 0) {
                    continue;
                }
                
                sexo = scanner.next().toUpperCase();
                salario = scanner.nextDouble();
                
                if (!sexo.matches("[MF]") || salario < 0) {
                    continue;
                }
                
                entradaValida = true;
            } catch (java.util.InputMismatchException e) {
                scanner.next();
                continue;
            }
            
            if (entradaValida) {
                somaSalarios += salario;
                contPessoas++;
                
                if (idade > maiorIdade) {
                    maiorIdade = idade;
                }
                if (idade < menorIdade) {
                    menorIdade = idade;
                }
                
                if (sexo.equals("F") && salario <= 200.00) {
                    contMulheresSalarioAte200++;
                }
                
                if (salario < menorSalario) {
                    menorSalario = salario;
                    dadosMenorSalario = String.format("Idade: %d, Sexo: %s, Salário: R$%.2f", idade, sexo, salario);
                }
            }
        }
        
        double mediaSalarios = 0.0;
        if (contPessoas > 0) {
            mediaSalarios = somaSalarios / contPessoas;
        }
        
        if (contPessoas > 0) {
            System.out.printf("Média de salários: R$%.2f\n", mediaSalarios);
            System.out.println("Maior idade: " + maiorIdade);
            System.out.println("Menor idade: " + menorIdade);
            System.out.println("Mulheres com salário até R$200,00: " + contMulheresSalarioAte200);
            System.out.println("Dados da pessoa com menor salário: " + dadosMenorSalario);
        }
    }
}