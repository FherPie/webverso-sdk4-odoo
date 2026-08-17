package com.webverso.odoo.json2.request;

import com.webverso.odoo.json2.domain.Domain;

import java.util.List;
import java.util.Map;

public record ProductSearchRequest(

    List<Object> domain,

    List<String> fields,

    Integer limit,

    Map<String, Object> context // <- Agrega este campo

) {

  private static final List<String> DEFAULT_FIELDS = List.of(
      "id",
      "name",
      "default_code",
      "list_price"
  );

  public static ProductSearchRequest byInternalReference(String defaultCode) {

    return new ProductSearchRequest(

        Domain.eq("default_code", defaultCode),

        DEFAULT_FIELDS,

        1,

         Map.of()
    );
  }

  public static ProductSearchRequest byName(String name, String lang) {

    return new ProductSearchRequest(

        Domain.ilike("name", name),

        DEFAULT_FIELDS,

        20,
        Map.of("lang", lang)
    );
  }
}