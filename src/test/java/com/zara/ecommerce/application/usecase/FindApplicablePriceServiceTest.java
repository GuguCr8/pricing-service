package com.zara.ecommerce.application.usecase;

import com.zara.ecommerce.domain.model.Price;
import com.zara.ecommerce.domain.port.PriceRepositoryPort;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

class FindApplicablePriceServiceTest {

  @Test
  void returns_price_from_port() {
    PriceRepositoryPort fake = (b, p, d) ->
        Optional.of(new Price(p, b, 7, d.minusHours(1), d.plusHours(1), new BigDecimal("9.99"), "EUR"));

    var svc = new FindApplicablePriceService(fake);

    var out = svc.execute(1, 35455L, LocalDateTime.parse("2020-06-14T10:00:00"));

    assertThat(out).isPresent();
    assertThat(out.get().priceList()).isEqualTo(7);
  }
}
