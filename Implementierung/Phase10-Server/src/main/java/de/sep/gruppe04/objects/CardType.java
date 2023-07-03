package de.sep.gruppe04.objects;

public enum CardType {
    JOKER("joker.png"), SKIP("skip.png"), NUMBER_CARD("number/");

    private final String path;

    CardType(String path) {
        this.path = path;
    }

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

