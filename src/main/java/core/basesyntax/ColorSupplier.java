package core.basesyntax;

import java.util.Random;

public class ColorSupplier {
    private final Random random = new Random();
    private final int NUMBER_OF_COLORS = ColorOfBall.values().length;
    public String getRandomColor() {
        int index = random.nextInt(NUMBER_OF_COLORS);
        ColorOfBall color = ColorOfBall.values()[index];
        return color.name();
    }
}
