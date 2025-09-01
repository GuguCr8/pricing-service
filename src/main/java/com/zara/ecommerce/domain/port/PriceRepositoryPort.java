package com.zara.ecommerce.domain.port;

import com.zara.ecommerce.domain.model.Price;
import java.time.LocalDateTime;
import java.util.Optional;

public interface PriceRepositoryPort {
  Optional<Price> findApplicablePrice(int brandId, long productId, LocalDateTime date);
}
