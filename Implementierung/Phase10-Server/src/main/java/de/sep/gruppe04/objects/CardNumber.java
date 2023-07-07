package de.sep.gruppe04.objects;

public enum CardNumber {
    ONE(1, "one.png"), TWO(2, "two.png"), THREE(3, "three.png"), FOUR(4, "four.png"), FIVE(5, "five.png"), SIX(6, "six.png"), SEVEN(7, "seven.png"), EIGHT(8, "eight.png"), NINE(9, "nine.png"), TEN(10, "ten.png"), ELEVEN(11, "eleven.png"), TWELVE(12, "twelve.png");

    private final int value;
    private final String path;

    CardNumber(int value, String path) {
        this.value = value;
        this.path = path;
    }

    public static CardNumber fromPath(String path) {
        for (CardNumber cardPath : CardNumber.values()) {
            if (cardPath.path.equals(path)) {
                return cardPath;
            }
        }

        return null;
    }

    public boolean isLess(CardNumber other) {
        return this.value < other.value;
    }

    public boolean isPrevTo(CardNumber other) {
        return other.value - this.value == 1;
    }

    public boolean isSuccTo(CardNumber other) {
        return this.value - other.value == 1;
    }

    public int getValue() {
        return value;
    }

    public String getPath() {
        return path;
    }
}
