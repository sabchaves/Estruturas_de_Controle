import java.util.Scanner;

public class questao19 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        double lucroTotal = 0.0;
        int contLucroMaior1000 = 0;
        int contLucroMenor200 = 0;
        
        while (true) {
            String tipoAcao = "";
            double precoCompra = 0.0;
            double precoVenda = 0.0;
            
            tipoAcao = scanner.next().toUpperCase();
            
            if (tipoAcao.equals("F")) {
                break;
            }
            
            try {
                precoCompra = scanner.nextDouble();
                precoVenda = scanner.nextDouble();
                
                if (precoCompra < 0 || precoVenda < 0) {
                    continue;
                }
            } catch (java.util.InputMismatchException e) {
                scanner.next();
                continue;
            }
            
            double lucroAcao = precoVenda - precoCompra;
            lucroTotal += lucroAcao;
            
            System.out.printf("Lucro por ação (%s): R$%.2f\n", tipoAcao, lucroAcao);
            
            if (lucroAcao > 1000.00) {
                contLucroMaior1000++;
            }
            if (lucroAcao < 200.00) {
                contLucroMenor200++;
            }
        }
        
        System.out.println("Ações com lucro > R$1000,00: " + contLucroMaior1000);
        System.out.println("Ações com lucro < R$200,00: " + contLucroMenor200);
        System.out.printf("Lucro total: R$%.2f\n", lucroTotal);
    }
}