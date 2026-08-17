package com.webverso.odoo.core.dto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public record CreateQuotationRequest(

    Long partnerId,

    List<QuotationLineRequest> lines,

    LocalDate validityDate,

    String customerReference,

    String notes

) {

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {

    private Long partnerId;
    private final List<QuotationLineRequest> lines = new ArrayList<>();
    private LocalDate validityDate;
    private String customerReference;
    private String notes;

    public Builder partnerId(Long partnerId) {
      this.partnerId = partnerId;
      return this;
    }

    public Builder addLine(QuotationLineRequest line) {
      this.lines.add(line);
      return this;
    }

    public Builder validityDate(LocalDate validityDate) {
      this.validityDate = validityDate;
      return this;
    }

    public Builder customerReference(String customerReference) {
      this.customerReference = customerReference;
      return this;
    }

    public Builder notes(String notes) {
      this.notes = notes;
      return this;
    }

    public CreateQuotationRequest build() {

      Objects.requireNonNull(partnerId, "partnerId es requerido");

      if (lines.isEmpty()) {
        throw new IllegalArgumentException(
            "La cotización debe tener al menos una línea"
        );
      }

      return new CreateQuotationRequest(
          partnerId,
          List.copyOf(lines),
          validityDate,
          customerReference,
          notes
      );
    }
  }
}