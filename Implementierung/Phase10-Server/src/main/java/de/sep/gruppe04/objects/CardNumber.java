package de.sep.gruppe04.objects;

public enum CardNumber {
    ONE(1), TWO(2), THREE(3), FOUR(4), FIVE(5), SIX(6), SEVEN(7), EIGHT(8), NINE(9), TEN(10), ELEVEN(11), TWELVE(12);

    private final int value;

    CardNumber(int value) {
        this.value = value;
    }

    public boolean isLess(CardNumber other) {
        return this.value < other.value;
    }

    public boolean isGreater(CardNumber other) {
        return this.value > other.value;
    }

    public boolean isPrevTo(CardNumber other) {
        return other.value - this.value == 1;
    }
}
