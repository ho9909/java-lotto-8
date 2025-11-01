package lotto;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.assertj.core.api.Assertions.*;

public class RankParamTest {
    @ParameterizedTest
    @CsvSource({
        "6,false,FIRST",
        "5,true,SECOND",
        "5,false,THRID",
        "4,false,FOURTH",
        "3,false,FIFTH"
    })
    void 랭크_매핑_파라미터(int match, boolean bonus, Rank expected) {
        assertThat(Rank.of(match, bonus)).isEqualTo(expected);
    }
}
