package com.webverso.odoo.json2.mapper;

import com.webverso.odoo.core.model.Product;
import com.webverso.odoo.json2.response.ProductResponse;

public final class ProductMapper {

  private ProductMapper() {
  }

  public static Product toModel(ProductResponse response) {

    if (response == null) {
      return null;
    }

    return new Product(
        response.id(),
        response.name(),
        response.default_code(),
        response.list_price()
    );
  }
}