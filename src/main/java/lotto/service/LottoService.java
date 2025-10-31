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
            int money = input.readMoney();
            List<Lotto> tickets = buy(money);
            output.printTickets(tickets);

            WinningNumbers winning = createWinning();
            Result result = compare(tickets, winning);
            output.printStatistics(result, money);
        } catch(IllegalArgumentException e) {
            System.out.println(e.getMessage());
            run();
        }
    }

    public List<Lotto> buy(int money) {
        int count = money / 1000;
        List<Lotto> list = new ArrayList<>();
        for(int i = 0; i < count; i++){
            list.add(new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6)));
        }
        return list;
    }

    private WinningNumbers createWinning() {
        List<Integer> nums = input.readWinningNumbers();
        int bonus = input.readBonusNumbers();
        Lotto winning  = new Lotto(nums);
        return new WinningNumbers(winning, bonus);
    }

    public Result compare(List<Lotto> tickets, WinningNumbers winning) {
        Result  r = new Result();
        for(Lotto t : tickets) {
            r.add(winning.match(t));
        }
        return r;
    }
}
