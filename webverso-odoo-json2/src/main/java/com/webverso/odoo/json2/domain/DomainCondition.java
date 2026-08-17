package com.webverso.odoo.json2.domain;

import java.util.List;

public record DomainCondition(
    String field,
    String operator,
    Object value
) {

  public List<Object> toList() {
    return List.of(field, operator, value);
  }
}