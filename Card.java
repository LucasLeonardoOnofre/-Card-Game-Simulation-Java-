public class Card {
    private int number;
    private String suit;

    // Constructor
    public Card(int number, String suit) {
        this.number = number;
        this.suit = suit;
    }

    // Getter for number
    public int getNumber() {
        return number;
    }

    // Getter for suit
    public String getSuit() {
        return suit;
    }

    // String representation
    public String print() {
        return number + " of " + suit;
    }

    // Equals method
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Card card = (Card) obj;
        return number == card.number && suit.equals(card.suit);
    }

    // Check valid play
    public boolean isValidPlay(Card c) {
        if (c == null) return false;

        // Same suit
        if (this.suit.equals(c.getSuit())) {
            return true;
        }

        // One higher or lower
        return this.number == c.getNumber() + 1 ||
               this.number == c.getNumber() - 1;
    }
}