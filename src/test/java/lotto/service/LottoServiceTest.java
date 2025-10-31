package lotto.service;


import lotto.*;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;


class LottoServiceTest {
@Test
void 구매장수는_금액_천원_단위() {
LottoService svc = new LottoService();
assertThat(svc.buy(8000)).hasSize(8);
}
}