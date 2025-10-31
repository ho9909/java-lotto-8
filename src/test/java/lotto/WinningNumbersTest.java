package lotto;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.*;

class WinningNumbersTest {
    @Test
    void 보너스_중복_불가() {
        Lotto w = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        assertThatThrownBy(() -> new WinningNumbers(w, 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @Test
    void 매칭_계산() {
        Lotto w = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers wn = new WinningNumbers(w, 7);
        assertThat(wn.match(new Lotto(List.of(1, 2, 3, 9, 10, 11)))).isEqualTo(Rank.FIFTH);
        assertThat(wn.match(new Lotto(List.of(1, 2, 3, 4, 5, 11)))).isEqualTo(Rank.THIRD);
        assertThat(wn.match(new Lotto(List.of(1, 2, 3, 4, 5, 7)))).isEqualTo(Rank.SECOND);
    }
}