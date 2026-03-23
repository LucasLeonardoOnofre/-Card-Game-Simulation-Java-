public class CardLinkedList {

    // Inner Node class
    private class Node {
        private Card card;
        private Node next;

        public Node(Card card) {
            this.card = card;
            this.next = null;
        }
    }

    private Node head;

    public CardLinkedList() {
        head = null;
    }

    // Check if empty
    public boolean isEmpty() {
        return head == null;
    }

    // Get length
    public int getLength() {
        int length = 0;
        Node current = head;

        while (current != null) {
            length++;
            current = current.next;
        }

        return length;
    }

    // Check if card exists
    public boolean hasCard(Card card) {
        Node current = head;

        while (current != null) {
            if (current.card.equals(card)) {
                return true;
            }
            current = current.next;
        }

        return false;
    }

    // Get card at index
    public Card getCardAt(int i) {
        Node current = head;
        int index = 0;

        while (current != null) {
            if (index == i) {
                return current.card;
            }
            current = current.next;
            index++;
        }

        return null; // out of bounds
    }

    // ADD TO HEAD
    public void add(Card c) {
        Node newNode = new Node(c);
        newNode.next = head;
        head = newNode;
    }

    // Remove first occurrence
    public void remove(Card c) {
        if (head == null) return;

        if (head.card.equals(c)) {
            head = head.next;
            return;
        }

        Node current = head;

        while (current.next != null) {
            if (current.next.card.equals(c)) {
                current.next = current.next.next;
                return;
            }
            current = current.next;
        }
    }

    // Print method, prints all cards in the list
    public void print() {
        Node current = head;

        while (current != null) {
            System.out.print(current.card.print());

            if (current.next != null) {
                System.out.print(", ");
            }

            current = current.next;
        }

        System.out.println();
    }

    // Play method
    public boolean play(CardLinkedList pile) {
        if (pile.isEmpty()) return false;

        Node current = head;
        Card topCard = pile.getCardAt(0);

        while (current != null) {
            if (current.card.isValidPlay(topCard)) {
                Card playedCard = current.card;

                remove(playedCard);
                pile.add(playedCard);

                return true;
            }
            current = current.next;
        }

        return false;
    }
}