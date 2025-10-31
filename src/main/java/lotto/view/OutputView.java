package lotto.view;

import lotto.*;
import java.util.*;

public class OutputView {
    public void printTickets(List<Lotto> tickets) {
        System.out.println();
        System.out.printf("%d 개를 구매했습니다. %n", tickets.size());
        for (Lotto t : tickets) {
            System.out.println(formatTicket(t));
        }
        System.out.println();
    }

    private String formatTicket(Lotto t) {
        return t.getNumbers().toString();
    }

    public void printStatistics(Result result, long spent) {
        System.out.println("당첨 통계---");
        Map<Rank, Integer> m = result.asMap();
        System.out.printf("3개 일치 (5,000원) - %d개%n", m.get(Rank.FIFTH));
        System.out.printf("4개 일치 (50,000원) - %d개%n", m.get(Rank.FOURTH));
        System.out.printf("5개 일치 (1,500,000원) - %d개%n", m.get(Rank.THIRD));
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개%n", m.get(Rank.SECOND));
        System.out.printf("6개 일치 (2,000,000,000원) - %d개%n", m.get(Rank.FIRST));
        System.out.printf("총 수익률은 %.1f%%입니다.%n", result.yieldPercent(spent));
    }
}
