import java.util.Scanner;

public class questao25 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        double totalInvestidoGeral = 0.0;
        double totalJurosPagos = 0.0;
        
        while (true) {
            int codigoCliente = 0;
            int tipoInvestimento = 0;
            double valor = 0.0;
            
            try {
                codigoCliente = scanner.nextInt();
                
                if (codigoCliente <= 0) {
                    break;
                }
                
                tipoInvestimento = scanner.nextInt();
                valor = scanner.nextDouble();
                
                if (valor <= 0 || (tipoInvestimento < 1 || tipoInvestimento > 3)) {
                    continue;
                }
            } catch (java.util.InputMismatchException e) {
                scanner.next();
                continue;
            }
            
            double taxaMensal = 0.0;
            String nomeInvestimento = "";
            
            switch (tipoInvestimento) {
                case 1:
                    taxaMensal = 0.015;
                    nomeInvestimento = "Poupança";
                    break;
                case 2:
                    taxaMensal = 0.02;
                    nomeInvestimento = "Plus";
                    break;
                case 3:
                    taxaMensal = 0.04;
                    nomeInvestimento = "Renda Fixa";
                    break;
            }
            
            double rendimentoMensal = valor * taxaMensal;
            totalInvestidoGeral += valor;
            totalJurosPagos += rendimentoMensal;
            
            System.out.printf("Cliente %d (%s) - Rendimento Mensal: R$%.2f\n", codigoCliente, nomeInvestimento, rendimentoMensal);
        }
        
        System.out.printf("Total Geral Investido: R$%.2f\n", totalInvestidoGeral);
        System.out.printf("Total Geral de Juros Pagos: R$%.2f\n", totalJurosPagos);
    }
}