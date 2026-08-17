package com.webverso.odoo.core.client;

import com.webverso.odoo.core.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductsClient {

  Optional<Product> findById(Long id);

  List<Product> searchByName(String name);

  Optional<Product> findByInternalReference(String defaultCode);

}
