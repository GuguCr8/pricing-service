package com.zara.ecommerce.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "PRICES")
public class PriceEntity {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "brand_id", nullable = false)  private Integer brandId;
  @Column(name = "product_id", nullable = false) private Long productId;
  @Column(name = "price_list", nullable = false) private Integer priceList;
  @Column(name = "start_date", nullable = false) private LocalDateTime startDate;
  @Column(name = "end_date", nullable = false)   private LocalDateTime endDate;
  @Column(name = "priority", nullable = false)   private Integer priority;
  @Column(name = "price", nullable = false, precision = 10, scale = 2) private BigDecimal price;
  @Column(name = "curr", nullable = false, length = 3) private String currency;

  public Long getId() { return id; }
  public Integer getBrandId() { return brandId; }
  public Long getProductId() { return productId; }
  public Integer getPriceList() { return priceList; }
  public LocalDateTime getStartDate() { return startDate; }
  public LocalDateTime getEndDate() { return endDate; }
  public Integer getPriority() { return priority; }
  public BigDecimal getPrice() { return price; }
  public String getCurrency() { return currency; }

  public void setId(Long id) { this.id = id; }
  public void setBrandId(Integer brandId) { this.brandId = brandId; }
  public void setProductId(Long productId) { this.productId = productId; }
  public void setPriceList(Integer priceList) { this.priceList = priceList; }
  public void setStartDate(LocalDateTime startDate) { this.startDate = startDate; }
  public void setEndDate(LocalDateTime endDate) { this.endDate = endDate; }
  public void setPriority(Integer priority) { this.priority = priority; }
  public void setPrice(BigDecimal price) { this.price = price; }
  public void setCurrency(String currency) { this.currency = currency; }
}
