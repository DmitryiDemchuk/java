package carddeck;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

class Deck {
    private static final List<String> SUITS = List.of("пик", "червей", "бубен", "треф");
    private static final List<String> RANKS = List.of(
            "2", "3", "4", "5", "6", "7", "8", "9", "10", "Валет", "Дама", "Король", "Туз");

    private final List<Card> cards = new ArrayList<>();
    private final Set<Card> dealtCards = new HashSet<>();

    Deck() {
        for (String suit : SUITS) {
            for (String rank : RANKS) {
                cards.add(new Card(rank, suit));
            }
        }
    }

    void shuffle() {
        Random random = new Random();
        for (int i = cards.size() - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            Card card = cards.get(i);
            cards.set(i, cards.get(j));
            cards.set(j, card);
        }
    }

    Card deal() {
        Card card = cards.removeLast();
        dealtCards.add(card);
        return card;
    }

    void returnCard(Card card) {
        if (!dealtCards.remove(card)) {
            throw new IllegalArgumentException("Эта карта не числится среди сданных.");
        }
        cards.add(card);
    }

    int size() {
        return cards.size();
    }

    record Card(String rank, String suit) {
        @Override
        public String toString() {
            return rank + " " + suit;
        }
    }
}
