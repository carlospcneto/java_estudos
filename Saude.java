import java.util.Scanner;

public class Saude {

    public static void cheers(int n){
        if (n == 0) {
            System.out.print("Hurra!!!");
        }
        else {
            System.out.print("Hip ");
            cheers(n-1);
        }
    }


    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Digite um número: ");
            int numero = scanner.nextInt();

            cheers(numero);

        }

    }
    
}
