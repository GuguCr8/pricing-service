package com.zara.ecommerce.application.usecase;

import com.zara.ecommerce.domain.model.Price;
import java.time.LocalDateTime;
import java.util.Optional;

public interface FindApplicablePriceUseCase {
  Optional<Price> execute(int brandId, long productId, LocalDateTime date);
}
