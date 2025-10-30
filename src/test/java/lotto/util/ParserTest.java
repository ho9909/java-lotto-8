package lotto.util;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

public class ParserTest {
    private final Parser p = new Parser();

    @Test
    void 금액_파싱() {
        assertThat(p.parseMoney("8000")).isEqualTo(8000);
        assertThatThrownBy(() -> p.parseMoney("750"))
        .isInstanceOf(IllegalArgumentException.class).hasMessageStartingWith("[ERROR]");
    }

    @Test
    void CSV_파싱() {
        assertThat(p.parseNumbersCsv("1,2,3,4,5,6", 6)).containsExactly(1,2,3,4,5,6);
        assertThatThrownBy(()-> p.parseNumbersCsv("1,2,3", 6)).
        isInstanceOf(IllegalArgumentException.class).hasMessageStartingWith("[ERROR]");
    }
}
