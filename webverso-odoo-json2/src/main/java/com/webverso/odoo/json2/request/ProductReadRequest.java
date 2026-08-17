package com.webverso.odoo.json2.request;

import com.webverso.odoo.core.request.ReadRequest;

import java.util.List;

public record ProductReadRequest(

    List<Long> ids,

    List<String> fields

) implements ReadRequest {

  private static final List<String> DEFAULT_FIELDS = List.of(
      "id",
      "name",
      "default_code",
      "list_price"
  );

  public static ProductReadRequest byId(Long id) {
    return new ProductReadRequest(
        List.of(id),
        DEFAULT_FIELDS
    );
  }

  public static ProductReadRequest byIds(List<Long> ids) {
    return new ProductReadRequest(
        ids,
        DEFAULT_FIELDS
    );
  }
}