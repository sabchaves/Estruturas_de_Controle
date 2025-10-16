public class questao5 {
    public static void main(String[] args) {
        
        for (int numero = 1; numero <= 10; numero++) {
            System.out.println("Tabuada de " + numero + ":");
            
            for (int i = 0; i <= 10; i++) {
                int resultado = numero * i;
                System.out.printf("%d x %d = %d\n", numero, i, resultado);
            }
            System.out.println();
        }
    }
}