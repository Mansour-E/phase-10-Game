package de.sep.gruppe04.objects;

public enum CardColor {
    RED("red/"), GREEN("green/"), PURPLE("purple/"), YELLOW("yellow/");

    private final String path;

    CardColor(String path) {
        this.path = path;
    }

    public static CardColor fromPath(String path) {
        for (CardColor cardColor : CardColor.values()) {
            if (cardColor.path.equals(path)) {
                return cardColor;
            }
        }

        return null;
    }

    public String getPath() {
        return path;
    }
}
