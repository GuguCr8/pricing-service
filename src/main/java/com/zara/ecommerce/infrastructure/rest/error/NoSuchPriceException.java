package com.zara.ecommerce.infrastructure.rest.error;

public class NoSuchPriceException extends RuntimeException {
  public NoSuchPriceException() { super("No applicable price found"); }
}
