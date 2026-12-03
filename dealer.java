public class Dealer extends Player {

    public Dealer() {
        super();
    }

    public boolean shouldHit() {

        return hand.calculateValue() < 17;
    }
}
