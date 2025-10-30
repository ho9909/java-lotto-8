package lotto;

import java.util.*;
// 로또 기본 클래스

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = toSortedImmutable(numbers);
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
        ensureRange(numbers);
        ensureUnique(numbers);
    }

    // TODO: 추가 기능 구현
    private void ensureRange(List<Integer> numbers) {
        for (Integer n : numbers) {
            if (n == null || n < 1 || n > 45) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이여야 합니다.");
            }
        }
    }

    private void ensureUnique(List<Integer> numbers) {
        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호에 중복이 있습니다.");
        }
    }

    private List<Integer> toSortedImmutable(List<Integer> src) {
        List<Integer> copy = new ArrayList<>(src);
        Collections.sort(copy);
        return Collections.unmodifiableList(copy);
    }

    public List<Integer> getNumbers() {
        return new ArrayList<>(numbers); // 방어적 복사
    }
}
