import java.util.Scanner;

public class FibonacciPares {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Cantidad de términos (N): ");
        int n = scanner.nextInt();
        
        if (n < 2) {
            System.out.println("Error: N debe ser mayor o igual que 2.");
        } else {
            long primero = 0;
            long segundo = 1;
            long sumaPares = 0;
            String serieTexto = "";
            
            for (int i = 1; i <= n; i++) {
                long actual;
                if (i == 1) {
                    actual = primero;
                } else if (i == 2) {
                    actual = segundo;
                } else {
                    actual = primero + segundo;
                    primero = segundo;
                    segundo = actual;
                }
                
                if (actual % 2 == 0) {
                    sumaPares += actual;
                }
                
                serieTexto += (i == 1) ? actual : " " + actual;
            }
            
            System.out.println("Serie: " + serieTexto);
            System.out.println("Suma de términos pares: " + sumaPares);
        }
        
        scanner.close();
    }
}
