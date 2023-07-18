package de.sep.gruppe04.objects;

/**
 * Es gibt 8 Joker (Wild) Karten, die als Karten jeder Farbe und jeder Zahl verwendet werden können.
 * Es gibt 4 Aussetzen (Skip) Karten. Mit den Skip-Karten können andere Spieler einen Zug überspringen und keine Karte spielen oder ziehen.
 * Es gibt insgesamt 96 Nummer-Karten von 1 bis 12.
 */
public enum CardType {
    JOKER("joker.png"), SKIP("skip.png"), NUMBER_CARD("number/");

    private final String path;

    CardType(String path) {
        this.path = path;
    }

    /**
     * Ermittelt den Typ anhand des Pfades
     *
     * @param path Der Pfad zum Typ
     * @return Den Typ
     */
    public static CardType fromPath(String path) {
        for (CardType cardType : CardType.values()) {
            if (cardType.path.equals(path)) {
                return cardType;
            }
        }

        return null;
    }

    public String getPath() {
        return path;
    }
}

