package lotto;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class ResultTest {
    @Test
    void 집계와_수익률() {
        Result r = new Result();
        r.add(Rank.FIFTH);
        r.add(Rank.FIRST);
        assertThat(r.asMap().get(Rank.FIFTH)).isEqualTo(1);
        assertThat(r.asMap().get(Rank.FIRST)).isEqualTo(1);
        assertThat(r.totalPrize()).isEqualTo(2_000_005_000L);
        assertThat(r.yieldPercent(8_000)).isGreaterThan(0.0);
    }
}