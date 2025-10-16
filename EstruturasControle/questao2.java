public class questao2 {
    public static void main(String[] args) {
        final double PRECO_INICIAL = 5.00;
        final int INGRESSOS_INICIAIS = 120;
        final double DESPESAS_FIXAS = 200.00;
        final double DESCONTO_PASSO = 0.50;
        final int AUMENTO_INGRESSOS = 26;
        final double PRECO_FINAL = 1.00;

        double lucroMaximo = -Double.MAX_VALUE;
        double precoMaximo = 0;
        int ingressosMaximo = 0;

        System.out.printf("%-8s %-12s %-10s %-10s %-10s\n", "Preço", "Ingressos", "Receita", "Despesas", "Lucro");
        System.out.println("--------------------------------------------------");

        for (double preco = PRECO_INICIAL; preco >= PRECO_FINAL - 0.001; preco -= DESCONTO_PASSO) {
            
            if (preco < PRECO_FINAL && PRECO_FINAL - preco > 0.001) {
                preco = PRECO_FINAL;
            }

            int passosDesconto = (int) Math.round((PRECO_INICIAL - preco) / DESCONTO_PASSO);
            int ingressos = INGRESSOS_INICIAIS + (passosDesconto * AUMENTO_INGRESSOS);
            double receita = preco * ingressos;
            double lucro = receita - DESPESAS_FIXAS;

            System.out.printf("R$%-6.2f %-12d R$%-7.2f R$%-7.2f R$%-7.2f %s\n", 
                                preco, ingressos, receita, DESPESAS_FIXAS, lucro, 
                                lucro > lucroMaximo ? "<< MAX" : "");

            if (lucro > lucroMaximo) {
                lucroMaximo = lucro;
                precoMaximo = preco;
                ingressosMaximo = ingressos;
            }
        }
        
        System.out.println("--------------------------------------------------");
        System.out.printf("\nLucro Máximo Encontrado: R$%.2f\n", lucroMaximo);
        System.out.printf("Preço por Ingresso Correspondente: R$%.2f\n", precoMaximo);
        System.out.printf("Quantidade de Ingressos Vendidos: %d\n", ingressosMaximo);
    }
}
