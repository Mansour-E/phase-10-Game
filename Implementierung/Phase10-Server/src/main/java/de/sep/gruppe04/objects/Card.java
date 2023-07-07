package de.sep.gruppe04.objects;

/**
 * Die Class Card bezeichnet Karten einer bestimmten Art, Farbe und Anzahl
 * @param type Nummerkarte, Aussetzen(Skip) Karte und Joker(Wild) Karte
 * @param color Red, Green, Purple, Yellow
 * @param number Von 1 - 12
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
}
