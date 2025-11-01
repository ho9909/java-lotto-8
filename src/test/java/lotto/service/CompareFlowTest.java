package lotto.service;

import lotto.*;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.*;

public class CompareFlowTest {
    @Test
    void 비교_흐름() {
        WinningNumbers w = new WinningNumbers(new Lotto(List.of(1,2,3,4,5,6)), 7);
        Result r = new Result();
        r.add(w.match(new Lotto(List.of(1,2,3,9,10,11))));
        r.add(w.match(new Lotto(List.of(1,2,3,4,5,7))));
        assertThat(r.asMap().get(Rank.FIFTH)).isEqualTo(1);
        assertThat(r.asMap().get(Rank.SECOND)).isEqualTo(1);
    }
}
