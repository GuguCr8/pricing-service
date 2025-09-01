package com.zara.ecommerce.infrastructure.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

public class PriceQueryDto {
  @NotNull @Positive
  @Schema(example="1", description="Brand id (1 = ZARA)")
  private Integer brandId;

  @NotNull @Positive
  @Schema(example="35455", description="Product id")
  private Long productId;

  @NotNull
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @Schema(example="2020-06-14T16:00:00", description="ISO-8601 (no timezone)")
  private LocalDateTime date;

  public Integer getBrandId() { return brandId; }
  public void setBrandId(Integer brandId) { this.brandId = brandId; }
  public Long getProductId() { return productId; }
  public void setProductId(Long productId) { this.productId = productId; }
  public LocalDateTime getDate() { return date; }
  public void setDate(LocalDateTime date) { this.date = date; }
}
