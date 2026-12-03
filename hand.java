import java.util.ArrayList;

public class Hand {

    private ArrayList<Card> cards;

    public Hand() {
        cards = new ArrayList<>();
    }

    public void addCard(Card card) {
        cards.add(card);
    }

    public int calculateValue() {

        int total = 0;
        int aces = 0;

        for (Card card : cards) {

            total += card.getValue();

            if (card.getRank().equals("Ace")) {
                aces++;
            }
        }

        // Change Aces from 11 to 1 when necessary
        while (total > 21 && aces > 0) {

            total -= 10;
            aces--;
        }

        return total;
    }

    public void displayHand() {

        for (Card card : cards) {
            System.out.println(card);
        }

        System.out.println("Hand value: " + calculateValue());
    }

    public void displayFirstCard() {

        if (!cards.isEmpty()) {
            System.out.println(cards.get(0));
        }
    }

    public void clear() {
        cards.clear();
    }
}
