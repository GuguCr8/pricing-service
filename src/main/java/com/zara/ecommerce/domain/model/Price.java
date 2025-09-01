package com.zara.ecommerce.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Price(
    long productId,
    int brandId,
    int priceList,
    LocalDateTime startDate,
    LocalDateTime endDate,
    BigDecimal amount,
    String currency
) {}
