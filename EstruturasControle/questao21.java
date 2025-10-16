import java.util.Scanner;

public class questao21 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int[] votosCandidatos = new int[4];
        int votosNulos = 0;
        int votosBrancos = 0;
        int totalVotos = 0;
        
        while (true) {
            int voto = -1;
            try {
                voto = scanner.nextInt();
                
                if (voto == 0) {
                    break;
                }
                
                if (voto >= 1 && voto <= 4) {
                    votosCandidatos[voto - 1]++;
                    totalVotos++;
                } else if (voto == 5) {
                    votosNulos++;
                    totalVotos++;
                } else if (voto == 6) {
                    votosBrancos++;
                    totalVotos++;
                } else {
                    continue;
                }
            } catch (java.util.InputMismatchException e) {
                scanner.next();
            }
        }
        
        if (totalVotos == 0) {
            return;
        }
        
        for (int i = 0; i < 4; i++) {
            System.out.println("Candidato " + (i + 1) + ": " + votosCandidatos[i] + " votos");
        }
        
        System.out.println("Votos Nulos (5): " + votosNulos);
        System.out.println("Votos Brancos (6): " + votosBrancos);
        System.out.println("Total de Votos: " + totalVotos);
        
        double percNulos = (double) votosNulos / totalVotos * 100;
        double percBrancos = (double) votosBrancos / totalVotos * 100;

        System.out.printf("Porcentagem de Votos Nulos: %.2f%%\n", percNulos);
        System.out.printf("Porcentagem de Votos Brancos: %.2f%%\n", percBrancos);
    }
}
