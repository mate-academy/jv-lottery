package core.basesyntax;

import java.util.Random;

public class Lottery {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 100;

    private final Random random = new Random();
    private final ColorSupplier colorSupplier = new ColorSupplier();

    public Ball getRandomBall() {
        int number = random.nextInt(MIN_NUMBER, MAX_NUMBER + 1);
        return new Ball(colorSupplier.getRandomColor(), number);
    }
}
