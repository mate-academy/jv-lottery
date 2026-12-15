package core.basesyntax;

import java.util.Random;

public class Lottery {
    private int MAX_NUMBER = 100;

    public Ball getRandomBall() {
        return new Ball(new ColorSupplier().getRandomColor(), 1 + new Random().nextInt(MAX_NUMBER));
    }
}
