package com.zara.ecommerce.application.usecase;

import com.zara.ecommerce.domain.model.Price;
import com.zara.ecommerce.domain.port.PriceRepositoryPort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class FindApplicablePriceService implements FindApplicablePriceUseCase {
  private final PriceRepositoryPort repository;

  public FindApplicablePriceService(PriceRepositoryPort repository) {
    this.repository = repository;
  }

  @Override
  public Optional<Price> execute(int brandId, long productId, LocalDateTime date) {
    return repository.findApplicablePrice(brandId, productId, date);
  }
}
