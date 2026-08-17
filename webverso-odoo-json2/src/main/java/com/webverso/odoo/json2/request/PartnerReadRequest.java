package com.webverso.odoo.json2.request;

import com.webverso.odoo.core.request.ReadRequest;

import java.util.List;

public record PartnerReadRequest(

    List<Long> ids,

    List<String> fields

) implements ReadRequest {

  private static final List<String> DEFAULT_FIELDS = List.of(
      "id",
      "name",
      "phone",
      "email"
  );

  public static PartnerReadRequest byId(Long id) {
    return new PartnerReadRequest(
        List.of(id),
        DEFAULT_FIELDS
    );
  }

  public static PartnerReadRequest byIds(List<Long> ids) {
    return new PartnerReadRequest(
        ids,
        DEFAULT_FIELDS
    );
  }

  public static PartnerReadRequest withFields(
      Long id,
      List<String> fields
  ) {
    return new PartnerReadRequest(
        List.of(id),
        fields
    );
  }
}