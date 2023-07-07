package de.sep.gruppe04.utils;

import de.sep.gruppe04.objects.Card;
import de.sep.gruppe04.objects.CardNumber;

import java.util.Comparator;

public class CardNumberComperator implements Comparator<Card> {
    @Override
    public int compare(Card o1, Card o2) {
        return o1.number().getValue() - o2.number().getValue();
    }
}
