import java.util.Scanner;

public class BlackjackGame {

    private Player player;
    private Dealer dealer;

    public BlackjackGame() {

        player = new Player();
        dealer = new Dealer();
    }

    public void start(Scanner input) {

        boolean playAgain = true;

        while (playAgain) {

            Deck deck = new Deck();

            player.resetHand();
            dealer.resetHand();

            // Deal cards
            player.getHand().addCard(deck.dealCard());
            dealer.getHand().addCard(deck.dealCard());

            player.getHand().addCard(deck.dealCard());
            dealer.getHand().addCard(deck.dealCard());

            System.out.println("\n===== BLACKJACK =====");

            // Display player cards
            System.out.println("\nYour cards:");

            player.getHand().displayHand();

            // Display dealer's visible card
            System.out.println("\nDealer's cards:");

            dealer.getHand().displayFirstCard();

            System.out.println("One card is hidden.");

            // Check for initial Blackjack
            boolean playerBlackjack =
                player.getHand().calculateValue() == 21;

            boolean dealerBlackjack =
                dealer.getHand().calculateValue() == 21;

            if (playerBlackjack || dealerBlackjack) {

                System.out.println("\nDealer's full hand:");

                dealer.getHand().displayHand();

                if (playerBlackjack && dealerBlackjack) {

                    System.out.println("Both have Blackjack! Tie!");

                } else if (playerBlackjack) {

                    System.out.println("Blackjack! You win!");

                    player.addPoint();

                } else {

                    System.out.println("Dealer has Blackjack!");
                }

            } else {

                // PLAYER TURN
                boolean playerTurn = true;

                while (playerTurn) {

                    System.out.println("\n1. Hit");
                    System.out.println("2. Stand");

                    System.out.print("Choose: ");

                    String choice = input.nextLine();

                    if (choice.equals("1")) {

                        player.getHand().addCard(deck.dealCard());

                        System.out.println("\nYour hand:");

                        player.getHand().displayHand();

                        if (player.getHand().calculateValue() > 21) {

                            System.out.println("Bust! Dealer wins.");

                            playerTurn = false;
                        }

                    } else if (choice.equals("2")) {

                        playerTurn = false;

                    } else {

                        System.out.println("Invalid choice.");
                    }
                }

                // DEALER TURN
                if (player.getHand().calculateValue() <= 21) {

                    System.out.println("\nDealer's turn:");

                    dealer.getHand().displayHand();

                    while (dealer.shouldHit()) {

                        System.out.println("\nDealer draws a card.");

                        dealer.getHand().addCard(deck.dealCard());

                        dealer.getHand().displayHand();
                    }

                    // DETERMINE WINNER
                    int playerValue =
                        player.getHand().calculateValue();

                    int dealerValue =
                        dealer.getHand().calculateValue();

                    System.out.println("\n===== RESULTS =====");

                    if (dealerValue > 21) {

                        System.out.println("Dealer busts! You win!");

                        player.addPoint();

                    } else if (playerValue > dealerValue) {

                        System.out.println("You win!");

                        player.addPoint();

                    } else if (playerValue < dealerValue) {

                        System.out.println("Dealer wins!");

                    } else {

                        System.out.println("It's a tie!");
                    }
                }
            }

            // Display points
            System.out.println("\nYour points: " + player.getPoints());

            // Play again
            System.out.print("\nPlay again? (yes/no): ");

            String answer = input.nextLine();

            if (!answer.equalsIgnoreCase("yes")) {

                playAgain = false;
            }
        }

        System.out.println("\nThanks for playing Blackjack!");

        System.out.println("Final points: " + player.getPoints());
    }
}
