package core.basesyntax;

import java.util.Random;

public class Lottery {
    private static final int MAX_BALL_NUMBER = 101;
    private static final Random RANDOM = new Random();

    private final ColorSupplier colorSupplier = new ColorSupplier();

    public Ball getRandomBall() {
        return new Ball(
                RANDOM.nextInt(MAX_BALL_NUMBER),
                colorSupplier.getRandomColor()
        );
    }
}
