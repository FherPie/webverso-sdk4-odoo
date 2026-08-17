package com.webverso.odoo.core.dto;

import java.math.BigDecimal;
import java.util.Objects;

public record QuotationLineRequest(

    Long productId,

    BigDecimal quantity,

    BigDecimal unitPrice

) {

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {

    private Long productId;
    private BigDecimal quantity = BigDecimal.ONE;
    private BigDecimal unitPrice;

    public Builder productId(Long productId) {
      this.productId = productId;
      return this;
    }

    public Builder quantity(BigDecimal quantity) {
      this.quantity = quantity;
      return this;
    }

    public Builder unitPrice(BigDecimal unitPrice) {
      this.unitPrice = unitPrice;
      return this;
    }

    public QuotationLineRequest build() {

      Objects.requireNonNull(productId, "productId es requerido");
      Objects.requireNonNull(quantity, "quantity es requerido");

      return new QuotationLineRequest(
          productId,
          quantity,
          unitPrice
      );
    }
  }
}