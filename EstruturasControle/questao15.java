import java.util.Scanner;

public class questao15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int NUM_PESSOAS = 10;
        
        int simTotal = 0;
        int naoTotal = 0;
        int mulheresSim = 0;
        
        int totalHomens = 0;
        int homensNao = 0;
        
        for (int i = 1; i <= NUM_PESSOAS; i++) {
            String sexo = "";
            String resposta = "";
            boolean entradaValida = false;
            
            while (!entradaValida) {
                sexo = scanner.next().toUpperCase();
                resposta = scanner.next().toUpperCase();
                
                if (sexo.matches("[MF]") && resposta.matches("[SN]")) {
                    entradaValida = true;
                }
            }
            
            if (sexo.equals("M")) {
                totalHomens++;
            }
            
            if (resposta.equals("S")) {
                simTotal++;
                if (sexo.equals("F")) {
                    mulheresSim++;
                }
            } else {
                naoTotal++;
                if (sexo.equals("M")) {
                    homensNao++;
                }
            }
        }
        
        double percHomensNao = 0.0;
        if (totalHomens > 0) {
            percHomensNao = (double) homensNao / totalHomens * 100;
        }

        System.out.println("O número de pessoas que responderam \"sim\": " + simTotal);
        System.out.println("O número de pessoas que responderam \"não\": " + naoTotal);
        System.out.println("O número de mulheres que responderam \"sim\": " + mulheresSim);
        System.out.printf("A porcentagem de homens que responderam \"não\" entre todos os homens: %.2f%%\n", percHomensNao);
    }
}