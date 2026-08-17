package com.webverso.odoo.core.relation;

import java.util.List;

public record RelationCommand(

    Integer operation,

    Integer id,

    Object values

) {

  public List<Object> toList() {

    return List.of(
        operation,
        id,
        values
    );
  }
}