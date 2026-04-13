public class Turtle {

    private double x, y;
    private double angle; // em graus
    private boolean penDown;

    public Turtle(double x, double y) {
        this.x = x;
        this.y = y;
        this.angle = 0; // apontando pra direita
        this.penDown = true;
    }

    public void forward(double dist) {
        double rad = Math.toRadians(angle);

        double newX = x + dist * Math.cos(rad);
        double newY = y + dist * Math.sin(rad);

        if (penDown) {
            StdDraw.line(x, y, newX, newY);
        }

        x = newX;
        y = newY;
    }

    public void turn(double degrees) {
        angle += degrees;
    }

    public void penUp() {
        penDown = false;
    }

    public void penDown() {
        penDown = true;
    }

    // opcional: ir direto pra um ponto
    public void goTo(double newX, double newY) {
        if (penDown) {
            StdDraw.line(x, y, newX, newY);
        }
        x = newX;
        y = newY;
    }
}