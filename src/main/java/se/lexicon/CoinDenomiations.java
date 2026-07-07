package se.lexicon;

public enum CoinDenomiations {

    ONE(1),
    TWO(2),
    FIVE(5),
    TEN(10),
    TWENTY(20),
    FIFTY(50);

    private final int value;

    CoinDenomiations(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}