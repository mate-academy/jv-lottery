package core.basesyntax;

public class Application {
    public static void main(String[] args) {
        int ballCoutn = 3;
        Lottery lottery = new Lottery();

        for (int index = 0; index < ballCoutn; index++) {
            Ball ball = lottery.getRandomBall();
            System.out.println(ball);
        }
    }
}
