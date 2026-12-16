package core.basesyntax;

import java.util.Random;

public class ColorSupplier {
    private final Random random = new Random();
    private final ColorOfBall[] colors = ColorOfBall.values();

    public String getRandomColor() {
        return colors[random.nextInt(colors.length)].name();
    }
}
