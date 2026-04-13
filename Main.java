public class Main {
    public static void main(String[] args) {

        StdDraw.setScale(0, 1);

        Turtle t = new Turtle(0.5, 0.5);

        // desenhar um quadrado
        for (int i = 0; i < 4; i++) {
            t.forward(0.2);
            t.turn(90);
        }

        // desenhar uma estrela
        t.turn(45);
        for (int i = 0; i < 5; i++) {
            t.forward(0.3);
            t.turn(144);
        }
    }
}