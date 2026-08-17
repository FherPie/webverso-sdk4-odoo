package com.webverso.odoo.core.relation;

import java.util.List;

public final class RelationCommands {

  private RelationCommands() {
  }

  public static List<Object> create(Object values) {

    return new RelationCommand(
        0,
        0,
        values
    ).toList();
  }

  public static List<Object> update(
      Long id,
      Object values
  ) {

    return new RelationCommand(
        1,
        id.intValue(),
        values
    ).toList();
  }

  public static List<Object> delete(Long id) {

    return new RelationCommand(
        2,
        id.intValue(),
        null
    ).toList();
  }

  public static List<Object> unlink(Long id) {

    return new RelationCommand(
        3,
        id.intValue(),
        null
    ).toList();
  }

  public static List<Object> link(Long id) {

    return new RelationCommand(
        4,
        id.intValue(),
        null
    ).toList();
  }

  public static List<Object> clear() {

    return new RelationCommand(
        5,
        0,
        null
    ).toList();
  }
}