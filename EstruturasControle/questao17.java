import java.util.Scanner;

public class questao17 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int[] audiencia = new int[4]; 
        int totalAudiencia = 0;
        
        while (true) {
            int canal = -1;
            try {
                canal = scanner.nextInt();
                
                if (canal == 0) {
                    break;
                }
                
                switch (canal) {
                    case 4:
                        audiencia[0]++;
                        totalAudiencia++;
                        break;
                    case 5:
                        audiencia[1]++;
                        totalAudiencia++;
                        break;
                    case 7:
                        audiencia[2]++;
                        totalAudiencia++;
                        break;
                    case 12:
                        audiencia[3]++;
                        totalAudiencia++;
                        break;
                    default:
                        break;
                }
            } catch (java.util.InputMismatchException e) {
                scanner.next();
            }
        }
        
        if (totalAudiencia > 0) {
            String[] canais = {"4", "5", "7", "12"};
            for (int i = 0; i < audiencia.length; i++) {
                double perc = (double) audiencia[i] / totalAudiencia * 100;
                System.out.printf("Canal %s: %.2f%%\n", canais[i], perc);
            }
        }
    }
}