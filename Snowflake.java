

import java.util.Scanner;

public class Snowflake {

    public static String koch(int n) {
        
        if (n == 0) {
            return "F";
        }

        String prev = koch(n - 1);
        StringBuilder next = new StringBuilder(prev.length() * 8);

        for (int i = 0; i < prev.length(); i++) {
            char c = prev.charAt(i);
            if (c == 'F') {
                next.append("FLFRFLF");
            } else {
                next.append(c);
            }
        }

        return next.toString();
    }

    public static void drawKoch(Turtle t, String instructions, double step) {
        for (int i = 0; i < instructions.length(); i++) {
            char c = instructions.charAt(i);

            if (c == 'F') {
                t.forward(step);
            } else if (c == 'L') {
                t.turn(60);
            } else if (c == 'R') {
                t.turn(-120);
            }
        }
    }

    public static void main(String[] args) {

        StdDraw.setScale(-1, 1);
        StdDraw.enableDoubleBuffering();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o nível N da curva de Koch (>= 0): ");

        int n = 3;
        if (scanner.hasNextInt()) {
            n = scanner.nextInt();
        }
        scanner.close();

        String instructions = koch(n);

        double sideLength = 1.6;
        double step = sideLength / Math.pow(3, n);
        double height = sideLength * Math.sqrt(3) / 2.0;

        // Vértice inicial de um triângulo equilátero com centróide em (0, 0).
        Turtle t = new Turtle(-sideLength / 2.0, height / 3.0);

        for (int i = 0; i < 3; i++) {
            drawKoch(t, instructions, step);
            t.turn(-120);
        }

        StdDraw.show();

    }
    
}
