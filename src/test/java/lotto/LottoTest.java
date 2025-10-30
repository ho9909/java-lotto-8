package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;


class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // TODO: 추가 기능 구현에 따른 테스트 코드 작성
    @Test
    void 유효성_검증과_정렬() {
        Lotto lotto  = new Lotto(List.of(45, 1, 3, 7, 9, 11));
        assertThat(lotto.getNumbers()).containsExactly(1,3,7,9,11,45);

        assertThatThrownBy(() -> new Lotto(List.of(1,2,3,4,5)))
        .isInstanceOf(IllegalArgumentException.class).hasMessageStartingWith("[ERROR]");

        assertThatThrownBy(() -> new Lotto(List.of(0,2,3,4,5,6))).isExactlyInstanceOf(IllegalArgumentException.class)
        .hasMessageStartingWith("[ERROR]");

        assertThatThrownBy(() -> new Lotto(List.of(1,1,3,4,5,6)))
        .isInstanceOf(IllegalArgumentException.class).hasMessageStartingWith("[ERROR]");
    }
}
