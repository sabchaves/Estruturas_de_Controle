import java.util.Scanner;

public class questao6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int NUM_TRANSACOES = 15;
        double totalVista = 0.0;
        double totalPrazo = 0.0;
        
        for (int i = 1; i <= NUM_TRANSACOES; i++) {
            String codigo = "";
            double valor = 0.0;
            boolean entradaValida = false;

            while (!entradaValida) {
                try {
                    codigo = scanner.next().toUpperCase();
                    if (!codigo.equals("V") && !codigo.equals("P")) {
                        continue;
                    }

                    valor = scanner.nextDouble();
                    
                    if (valor <= 0) {
                        continue;
                    }
                    entradaValida = true;
                    
                } catch (java.util.InputMismatchException e) {
                    scanner.next();
                }
            }
            
            if (codigo.equals("V")) {
                totalVista += valor;
            } else if (codigo.equals("P")) {
                totalPrazo += valor;
            }
        }
        
        double totalGeral = totalVista + totalPrazo;
        double primeiraPrestacao = totalPrazo / 3.0;

        System.out.printf("Valor total das compras à vista: R$%.2f\n", totalVista);
        System.out.printf("Valor total das compras a prazo: R$%.2f\n", totalPrazo);
        System.out.printf("Valor total das compras efetuadas: R$%.2f\n", totalGeral);
        System.out.printf("Valor da primeira prestação a prazo: R$%.2f\n", primeiraPrestacao);
    }
}