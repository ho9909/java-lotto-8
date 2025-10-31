package lotto;

public enum Rank {
    FIRST(6, 2_000_000_000, false),
    SECOND(5, 30_000_000, true),
    THIRD(5, 1_500_000, false),
    FOURTH(4, 50_000, false),
    FIFTH(3, 5_000, false);

    private final int matchCount;
    private final int prize;
    private final boolean requiresBonus;

    Rank(int matchCount, int prize, boolean requiresBonus) {
        this.matchCount = matchCount;
        this.prize = prize;
        this.requiresBonus = requiresBonus;
    }

    public int prize() {
        return prize;
    }

    public static Rank of(int matchCount, boolean bonusMatched) {
        if (matchCount == 6)
            return FIRST;
        if (matchCount == 5 && bonusMatched)
            return SECOND;
        if (matchCount == 5)
            return THIRD;
        if (matchCount == 4)
            return FOURTH;
        if (matchCount == 3)
            return FIFTH;
        return null; // 집계 제외
    }
}
