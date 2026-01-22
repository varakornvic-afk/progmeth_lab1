package logic;

import java.util.ArrayList;

public class UnitDeck {

    private ArrayList<CardCounter> cardsInDeck;
    private String deckName;

    // Constructor
    public UnitDeck(String deckName) {
        this.cardsInDeck = new ArrayList<>();
        setDeckName(deckName);
    }

    // Add card
    public void addCard(UnitCard newCard, int count) {
        if (count <= 0) return;

        for (CardCounter cc : cardsInDeck) {
            if (cc.getCard().equals(newCard)) {
                cc.setCount(cc.getCount() + count);
                return;
            }
        }

        cardsInDeck.add(new CardCounter(newCard, count));
    }

    // Remove card
    public void removeCard(UnitCard toRemove, int count) {
        if (count <= 0) return;

        for (int i = 0; i < cardsInDeck.size(); i++) {
            CardCounter cc = cardsInDeck.get(i);

            if (cc.getCard().equals(toRemove)) {
                cc.setCount(cc.getCount() - count);

                if (cc.getCount() <= 0) {
                    cardsInDeck.remove(i);
                }
                return;
            }
        }
    }

    // Total number of cards
    public int cardCount() {
        int sum = 0;
        for (CardCounter cc : cardsInDeck) {
            sum += cc.getCount();
        }
        return sum;
    }

    // Check if card exists in deck
    public boolean existsInDeck(UnitCard card) {
        for (CardCounter cc : cardsInDeck) {
            if (cc.getCard().equals(card) && cc.getCount() > 0) {
                return true;
            }
        }
        return false;
    }

    // equals (compare deck name)
    public boolean equals(UnitDeck other) {
        if (other == null) return false;
        return this.deckName.equals(other.deckName);
    }

    // Getter & Setter
    public String getDeckName() {
        return deckName;
    }

    public void setDeckName(String deckName) {
        if (deckName == null || deckName.isBlank()) {
            this.deckName = "Untitled Deck";
        } else {
            this.deckName = deckName;
        }
    }

    public ArrayList<CardCounter> getCardsInDeck() {
        return cardsInDeck;
    }

    public void setCardsInDeck(ArrayList<CardCounter> cardsInDeck) {
        this.cardsInDeck = cardsInDeck;
    }
}