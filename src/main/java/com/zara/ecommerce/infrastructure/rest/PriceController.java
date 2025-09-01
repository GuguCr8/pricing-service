package com.zara.ecommerce.infrastructure.rest;

import com.zara.ecommerce.application.usecase.FindApplicablePriceUseCase;
import com.zara.ecommerce.infrastructure.rest.dto.PriceQueryDto;
import com.zara.ecommerce.infrastructure.rest.dto.PriceResponseDto;
import com.zara.ecommerce.infrastructure.rest.error.NoSuchPriceException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/prices")
public class PriceController {

  private final FindApplicablePriceUseCase useCase;

  public PriceController(FindApplicablePriceUseCase useCase) {
    this.useCase = useCase;
  }

  @Operation(summary = "Get applicable price",
      description = "Returns the single applicable price for given brandId, productId and date.")
  @ApiResponses({
      @ApiResponse(responseCode = "200", description = "Price found"),
      @ApiResponse(responseCode = "400", description = "Invalid or missing parameters"),
      @ApiResponse(responseCode = "404", description = "No applicable price")
  })
  @GetMapping(produces = "application/json")
  public ResponseEntity<PriceResponseDto> get(@Validated @ParameterObject PriceQueryDto q) {
    var price = useCase.execute(q.getBrandId(), q.getProductId(), q.getDate())
        .orElseThrow(NoSuchPriceException::new);

    return ResponseEntity.ok(new PriceResponseDto(
        price.productId(), price.brandId(), price.priceList(),
        price.startDate(), price.endDate(), price.amount(), price.currency()
    ));
  }
}
