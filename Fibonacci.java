import java.util.Scanner;

public class Fibonacci {

    public static int calcular(int n){
        if (n == 0){
            return 0;
        }
        if (n == 1){
            return 1;
        }

        return calcular(n-1) + calcular(n-2);
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Digite n para o calculo da sequência de Fibonacci. ");
            int numero = scanner.nextInt();

            int resultado = calcular(numero);
            System.out.println("Fibonacci de " + numero + ": " + resultado);

            
        }

    }
    
}
