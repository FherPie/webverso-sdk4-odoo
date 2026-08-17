package com.webverso.odoo.json2.domain;

import java.util.Arrays;
import java.util.List;

public final class Domain {

  private Domain() {
  }

  public static List<Object> eq(
      String field,
      Object value
  ) {
    return List.of(
        new DomainCondition(field, "=", value).toList()
    );
  }

  public static List<Object> ilike(
      String field,
      String value
  ) {
    return List.of(
        new DomainCondition(field, "ilike", value).toList()
    );
  }

  public static List<Object> in(
      String field,
      List<?> values
  ) {
    return List.of(
        new DomainCondition(field, "in", values).toList()
    );
  }

  public static List<Object> and(List<Object>... conditions) {

    return Arrays.stream(conditions)
        .flatMap(List::stream)
        .toList();
  }
}