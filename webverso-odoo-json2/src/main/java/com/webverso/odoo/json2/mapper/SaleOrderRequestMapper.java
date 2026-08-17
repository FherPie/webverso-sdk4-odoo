package com.webverso.odoo.json2.mapper;

import com.webverso.odoo.core.dto.CreateQuotationRequest;
import com.webverso.odoo.core.dto.QuotationLineRequest;
import com.webverso.odoo.core.relation.RelationCommands;
import com.webverso.odoo.json2.request.SaleOrderCreateRequest;
import com.webverso.odoo.json2.request.SaleOrderLineCreateRequest;

import java.util.List;

public final class SaleOrderRequestMapper {

  private SaleOrderRequestMapper() {
  }

  public static SaleOrderCreateRequest toRequest(
      CreateQuotationRequest request
  ) {

    List<List<Object>> lines = request.lines()
        .stream()
        .map(SaleOrderRequestMapper::toRelationCommand)
        .toList();

    return new SaleOrderCreateRequest(
        request.partnerId(),
        lines,
        request.validityDate(),
        request.customerReference(),
        request.notes()
    );
  }

  private static List<Object> toRelationCommand(
      QuotationLineRequest line
  ) {

    SaleOrderLineCreateRequest values =
        new SaleOrderLineCreateRequest(
            line.productId(),
            line.quantity(),
            line.unitPrice()
        );

    return RelationCommands.create(values);
  }
}