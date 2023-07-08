package de.sep.gruppe04.objects;

/**
 * Die Class Card bezeichnet Karten einer bestimmten Art, Farbe und Anzahl
 *
 * @param type   Nummer-Karte, Aussetzen (Skip) Karte und Joker (Wild) Karte
 * @param color  Red, Green, Purple, Yellow
 * @param number Von 1 bis 12
 */
public record Card(CardType type, CardColor color, CardNumber number) {
    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }

        if (obj.getClass() != this.getClass()) {
            return false;
        }

        Card otherCard = (Card) obj;

        return this.type == otherCard.type && this.color == otherCard.color && this.number == otherCard.number;
    }

    /**
     * Gibt zurück wie viele Punkte die Karte Wert ist
     *
     * @return Den Wert der Karte
     */
    public int getValue() {
        if (type == CardType.JOKER) return 20;
        if (type == CardType.SKIP) return 15;
        if (number.getValue() >= 10) return 10;
        return 5;
    }
}
