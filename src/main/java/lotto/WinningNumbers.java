package lotto;

import java.util.*;

public class WinningNumbers {
    private final Lotto winning;
    private final int bonus;

    public WinningNumbers(Lotto winning, int bonus) {
        validateBonus(winning, bonus);
        this.winning = winning;
        this.bonus = bonus;
    }

    private void validateBonus(Lotto winning, int bonus) {
        if (bonus < 1 || bonus > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이여야 합니다.");
        }
        if (winning.getNumbers().contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨번호와 중복될 수 없습니다.");
        }
    }

    public Rank match(Lotto ticket) {
        int matches = countMaches(ticket);
        boolean bounsMatched = ticket.getNumbers().contains(bonus);
        return Rank.of(matches, bounsMatched);
    }

    private int countMaches(Lotto ticket) {
        int cnt = 0;
        return cnt;
    }
}
