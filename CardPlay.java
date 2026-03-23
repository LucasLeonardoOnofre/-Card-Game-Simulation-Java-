import java.util.Random;// Imports the Random class from the Java utility library

public class CardPlay {

    public static void main(String[] args) {  

        // Create the deck of cards using a linked list
        CardLinkedList deck = createDeck();

        // Define number of players
        int numPlayers = 4;

        // Create an array to hold each player's hand (linked lists)
        CardLinkedList[] players = new CardLinkedList[numPlayers];

        // Initialize each player's hand as an empty linked list
        for (int i = 0; i < numPlayers; i++) {
            players[i] = new CardLinkedList();
        }

        // Deal 5 cards to each player from the deck
        dealCards(deck, players, 5);

        // Create a pile (discard/play pile)
        CardLinkedList pile = new CardLinkedList();

        // Add one random card from the deck to start the pile
        pile.add(drawRandom(deck));

        // Flag to control the game loop
        boolean gameOver = false;

        // Main game loop runs until the game ends
        while (!gameOver) {

            // Loop through each player in turn
            for (int i = 0; i < numPlayers; i++) {

                // Attempt to play a card onto the pile
                boolean played = players[i].play(pile);

                // If the player cannot play and the deck is not empty, draw a card
                if (!played && !deck.isEmpty()) {
                    players[i].add(drawRandom(deck));
                }

                // Check if the game should end:
                // Either a player has no cards left OR the deck is empty
                if (players[i].isEmpty() || deck.isEmpty()) {
                    gameOver = true;
                    break; // Exit the loop early if game ends
                }
            }
        }

        // Display the final state of the pile
        System.out.println("Final pile:");
        pile.print();

        // Display the final hands of all players and determine winners
        System.out.println("\nFinal hands:");
        printWinners(players);
    }


    // Method to create a full deck of 52 cards
    public static CardLinkedList createDeck() {
        CardLinkedList deck = new CardLinkedList();

        // Array of card suits
        String[] suits = {"Clubs", "Diamonds", "Hearts", "Spades"};

        // Loop through each suit
        for (String suit : suits) {

            // Loop through card values from 1 to 13
            for (int i = 1; i <= 13; i++) {

                // Add each card to the deck
                deck.add(new Card(i, suit));
            }
        }

        return deck; // Return the completed deck
    }

    // Method to deal a specified number of cards to each player
    public static void dealCards(CardLinkedList deck, CardLinkedList[] players, int cardsEach) {

        // Repeat for the number of cards to deal
        for (int i = 0; i < cardsEach; i++) {

            // Loop through each player
            for (int j = 0; j < players.length; j++) {

                // Only deal if the deck is not empty
                if (!deck.isEmpty()) {

                    // Draw a random card and add it to the player's hand
                    players[j].add(drawRandom(deck));
                }
            }
        }
    }

    // Method to draw a random card from the deck
    public static Card drawRandom(CardLinkedList deck) {

        // Create a random number generator
        Random rand = new Random();

        // Pick a random index within the deck size
        int index = rand.nextInt(deck.getLength());

        // Get the card at that index
        Card c = deck.getCardAt(index);

        // Remove the selected card from the deck
        deck.remove(c);

        // Return the drawn card
        return c;
    }

    // Method to print all players' hands and determine the winner(s)
    public static void printWinners(CardLinkedList[] players) {

        // Assume the smallest hand size is very large initially
        int min = Integer.MAX_VALUE;

        // Find the smallest hand size among players
        for (int i = 0; i < players.length; i++) {
            int size = players[i].getLength();

            // Update minimum if a smaller hand is found
            if (size < min) {
                min = size;
            }
        }

        // Print each player's hand and check if they are the winner
        for (int i = 0; i < players.length; i++) {

            // Print player number
            System.out.print("Player " + (i + 1) + "   ");

            // Print the cards in the player's hand
            players[i].print();

            // If this player has the smallest hand size, they win
            if (players[i].getLength() == min) {
                System.out.println("WINNER! Player " + (i + 1));
            }
        }
    }
}