package core.basesyntax;

public class Ball {
    private String color;
    private int number;

    public String getCollorOfBall() {
        return color;
    }

    public int getNumberOfBall() {
        return number;
    }

    public Ball(String color, int number) {
        this.color = color;
        this.number = number;
    }

    @Override
    public String toString() {
        return color + " " + number;
    }
}
