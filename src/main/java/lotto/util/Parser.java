package lotto.util;

import java.util.*;

public class Parser {
    public int parseMoney(String line) {
        int value = parseInt(line, "[ERROR] 금액은 숫자여야 합니다.");
        if (value < 1000 || value % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 금액은 1000원 단위의 양수여야 합니다.");
        }
        return value;
    }

    public List<Integer> parseNumbersCsv(String line, int expectedSize) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 비어 있을 수 없습니다.");
        }
        String[] parts = line.split(",");
        if (parts.length  != expectedSize) {
            throw new IllegalArgumentException("[ERROR] 번호의 개수가 올바르지 않습니다.");
        }

        List<Integer> nums = new ArrayList<>();
        for (String p : parts) {
            nums.add(parseInt(p.trim(), "[ERROR] 번호는 정수여야 합니다."));
        }
        return nums;
    }

    public int parseBonus(String line) {
        return parseInt(line, "[ERROR] 보너스 번호는 정수여야 합니다.");
    }

    private int parseInt(String s, String error) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception e) {
            throw new IllegalArgumentException(error);
        }
    }
}
