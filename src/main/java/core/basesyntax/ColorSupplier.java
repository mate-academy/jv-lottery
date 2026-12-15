package core.basesyntax;

import java.util.Random;

public class ColorSupplier {
    public String getRandomColor() {
        int index = new Random().nextInt(ColorOfBall.values().length);
        ColorOfBall color = ColorOfBall.values()[index];
        return color.name();
    }
}
