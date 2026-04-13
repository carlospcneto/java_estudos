import java.util.Scanner;

public class Reverse {

    public static void imprimir(int n) {
        if (n < 10) {
            System.out.print(n);
            
        } else {
            int resto = n % 10;
            System.out.print(resto + "\n");
            imprimir(n / 10);
        }
    }


    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Digite um número para o reverse: ");
            int numero = scanner.nextInt();
            
            imprimir(numero);
            System.out.println();
        }
    
    }    
}
