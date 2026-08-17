package com.webverso.odoo.json2.request;

import com.webverso.odoo.core.request.ReadRequest;

import java.util.List;

public record SaleOrderReadRequest(

    List<Long> ids,

    List<String> fields

) implements ReadRequest {

  private static final List<String> DEFAULT_FIELDS = List.of(
      "id",
      "name",
      "state",
      "amount_untaxed",
      "amount_tax",
      "amount_total",
      "partner_id"
  );

  public static SaleOrderReadRequest byId(Long id) {
    return new SaleOrderReadRequest(
        List.of(id),
        DEFAULT_FIELDS
    );
  }

  public static SaleOrderReadRequest byIds(List<Long> ids) {
    return new SaleOrderReadRequest(
        ids,
        DEFAULT_FIELDS
    );
  }
}