package com.zara.ecommerce.infrastructure.persistence;

import com.zara.ecommerce.domain.model.Price;
import com.zara.ecommerce.domain.port.PriceRepositoryPort;
import com.zara.ecommerce.infrastructure.persistence.entity.PriceEntity;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public class PriceRepositoryAdapter implements PriceRepositoryPort {

  private final SpringDataPriceRepository jpa;

  public PriceRepositoryAdapter(SpringDataPriceRepository jpa) {
    this.jpa = jpa;
  }

  @Override
  public Optional<Price> findApplicablePrice(int brandId, long productId, LocalDateTime date) {
    return jpa.findTop1ByBrandIdAndProductIdAndStartDateLessThanEqualAndEndDateGreaterThanEqualOrderByPriorityDescPriceListDesc(
            brandId, productId, date, date)
        .map(PriceRepositoryAdapter::toDomain);
  }

  private static Price toDomain(PriceEntity e) {
    return new Price(e.getProductId(), e.getBrandId(), e.getPriceList(),
        e.getStartDate(), e.getEndDate(), e.getPrice(), e.getCurrency());
  }
}
