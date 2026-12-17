package carddeck;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Deck deck = new Deck();
        deck.shuffle();

        List<Deck.Card> hand = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            hand.add(deck.deal());
        }
        System.out.println("Рука: " + hand);
        System.out.println("Карт в колоде: " + deck.size());

        Deck.Card card = hand.getFirst();
        deck.returnCard(card);
        hand.removeFirst();
        System.out.println("Вернули: " + card + ". Карт в колоде: " + deck.size());

        try {
            deck.returnCard(card);
            assert false : "Повторный возврат должен быть отклонён.";
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
        assert deck.size() == 50 && hand.size() == 2;
    }
}
