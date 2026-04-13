import java.util.Scanner;

public class Fatorial {

    public static int calcular(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * calcular(n - 1);
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Digite um número para calcular o fatorial: ");
            int numero = scanner.nextInt();
            
            int resultado = calcular(numero);
            System.out.println("Fatorial de " + numero + ": " + resultado);
        }
    }
}
