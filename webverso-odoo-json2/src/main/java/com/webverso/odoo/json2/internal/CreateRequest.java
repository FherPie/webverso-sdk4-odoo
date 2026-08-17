package com.webverso.odoo.json2.internal;

import java.util.List;

public record CreateRequest<T>(

    List<T> vals_list

) {

  public static <T> CreateRequest<T> single(T value) {

    return new CreateRequest<>(
        List.of(value)
    );
  }
}