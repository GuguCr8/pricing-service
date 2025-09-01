package com.zara.ecommerce.infrastructure.rest.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PriceResponseDto(
    long productId, int brandId, int priceList,
    LocalDateTime startDate, LocalDateTime endDate,
    BigDecimal price, String currency
) {}
