package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.*;
import lotto.view.*;

import java.util.*;

public class LottoService {
    private final InputView input = new InputView();
    private final OutputView output = new OutputView();

    public void run() {
        try {
            int money = promptMoney();
            List<Lotto> tickets = buy(money);
            output.printTickets(tickets);

            WinningNumbers winning = promptWinning();
            Result result = compare(tickets, winning);
            output.printStatistics(result, money);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            run();
        }
    }

    private int promptMoney() {
        while (true) {
            try {
                return input.readMoney();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private WinningNumbers promptWinning() {
        while(true) {
            try {
                List<Integer> nums = input.readWinningNumbers();
                int bonus = input.readBonusNumbers();
                return new WinningNumbers(new Lotto(nums), bonus);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public List<Lotto> buy(int money) {
        int count = money / 1000;
        List<Lotto> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            list.add(new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6)));
        }
        return list;
    }

    public Result compare(List<Lotto> tickets, WinningNumbers winning) {
        Result r = new Result();
        for (Lotto t : tickets) {
            r.add(winning.match(t));
        }
        return r;
    }
}
