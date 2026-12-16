import java.util.Scanner;

public class SerieAlternada {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese la cantidad de términos (N): ");
        int n = scanner.nextInt();
        
        if (n <= 0) {
            System.out.println("Error: La cantidad de términos debe ser un entero positivo.");
        } else {
            long sumaTotal = 0; // Se usa long para evitar desbordamiento si N es grande
            String desarrollo = "";
            
            for (int i = 1; i <= n; i++) {
                long termino = (long) i * i;
                
                if (i % 2 != 0) {
                    // Posición impar: se suma
                    sumaTotal += termino;
                    desarrollo += (i == 1) ? "+" + termino : " + " + termino;
                } else {
                    // Posición par: se resta
                    sumaTotal -= termino;
                    desarrollo += " - " + termino;
                }
            }
            
            System.out.println("Desarrollo: " + desarrollo);
            System.out.println("Resultado total de la serie: " + sumaTotal);
        }
        
        scanner.close();
    }
}
