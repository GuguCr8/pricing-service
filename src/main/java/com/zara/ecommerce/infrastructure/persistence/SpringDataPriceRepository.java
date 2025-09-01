package com.zara.ecommerce.infrastructure.persistence;

import com.zara.ecommerce.infrastructure.persistence.entity.PriceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Optional;

public interface SpringDataPriceRepository extends JpaRepository<PriceEntity, Long> {
  Optional<PriceEntity>
  findTop1ByBrandIdAndProductIdAndStartDateLessThanEqualAndEndDateGreaterThanEqualOrderByPriorityDescPriceListDesc(
      int brandId, long productId, LocalDateTime date1, LocalDateTime date2);
}
