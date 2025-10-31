package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.util.Parser;

import java.util.List;

public class InputView {
    private final Parser parser = new Parser();

    public int readMoney(){
        System.out.println("구입 금액을 입력해 주세요.");
        String line = Console.readLine();
        return parser.parseMoney(line);
    }

    public List<Integer> readWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
        String line = Console.readLine();
        return parser.parseNumbersCsv(line, 6);
    }

    public int readBonusNumbers() {
        System.out.println("보너스 번호를 입력해 주세요");
        String line = Console.readLine();
        return parser.parseBonus(line);
    }
}
