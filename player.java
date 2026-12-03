public class Player {

    protected Hand hand;

    private int points;

    public Player() {

        hand = new Hand();
        points = 0;
    }

    public Hand getHand() {
        return hand;
    }

    public int getPoints() {
        return points;
    }

    public void addPoint() {
        points++;
    }

    public void resetHand() {
        hand.clear();
    }
}
