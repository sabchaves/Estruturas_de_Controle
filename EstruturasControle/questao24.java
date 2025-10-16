import java.util.Scanner;

public class questao24 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;
        boolean primeiroValor = true;
        
        while (true) {
            int valor = -1;
            try {
                valor = scanner.nextInt();
                
                if (valor == 0) {
                    break;
                }
                
                if (valor < 0) {
                    continue;
                }
                
                if (primeiroValor) {
                    maior = valor;
                    menor = valor;
                    primeiroValor = false;
                } else {
                    if (valor > maior) {
                        maior = valor;
                    }
                    if (valor < menor) {
                        menor = valor;
                    }
                }
            } catch (java.util.InputMismatchException e) {
                scanner.next();
            }
        }
        
        if (!primeiroValor) {
            System.out.println("Maior valor: " + maior);
            System.out.println("Menor valor: " + menor);
        }
    }
}