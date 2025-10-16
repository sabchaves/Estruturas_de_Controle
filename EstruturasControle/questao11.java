import java.util.Scanner;

public class questao11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        double valorCarro = 0.0;
        while (valorCarro <= 0) {
            try {
                valorCarro = scanner.nextDouble();
                if (valorCarro <= 0) {
                    System.out.println("Valor deve ser positivo.");
                }
            } catch (java.util.InputMismatchException e) {
                scanner.next();
            }
        }
        
        int[] parcelas = {6, 12, 18, 24, 30, 36, 42, 48, 54, 60};
        double[] acrescimos = {0.03, 0.06, 0.09, 0.12, 0.15, 0.18, 0.21, 0.24, 0.27, 0.30};
        
        System.out.printf("%-10s %-10s %-12s %-10s\n", "Modo", "Parcelas", "Preço Final", "Valor Parcela");
        System.out.println("-----------------------------------------------------");

        double precoVista = valorCarro * 0.80;
        System.out.printf("%-10s %-10s R$%-9.2f R$%-9.2f\n", "À Vista", "-", precoVista, precoVista);
        
        for (int i = 0; i < parcelas.length; i++) {
            int numParcelas = parcelas[i];
            double taxaAcrescimo = acrescimos[i];

            double precoFinal = valorCarro * (1 + taxaAcrescimo);
            double valorParcela = precoFinal / numParcelas;
            
            System.out.printf("%-10s %-10d R$%-9.2f R$%-9.2f\n", 
                              "A Prazo", numParcelas, precoFinal, valorParcela);
        }
    }
}