package com.webverso.odoo.json2.client;

import com.fasterxml.jackson.core.type.TypeReference;
import com.webverso.odoo.core.client.ProductsClient;
import com.webverso.odoo.core.model.OdooModels;
import com.webverso.odoo.core.model.Product;
import com.webverso.odoo.json2.request.ProductReadRequest;
import com.webverso.odoo.json2.internal.Json2Gateway;
import com.webverso.odoo.json2.mapper.ProductMapper;
import com.webverso.odoo.json2.request.ProductSearchRequest;
import com.webverso.odoo.json2.response.ProductResponse;

import java.util.List;
import java.util.Optional;

public final class Json2ProductsClient implements ProductsClient {

  private final Json2Gateway gateway;

  public Json2ProductsClient(Json2Gateway gateway) {
    this.gateway = gateway;
  }

  @Override
  public Optional<Product> findById(Long id) {

    List<ProductResponse> products =
        gateway.read(

            OdooModels.PRODUCT.nombreModelo(),

            ProductReadRequest.byId(id),

            new TypeReference<>() {}

        );

    return products.stream()
        .findFirst()
        .map(ProductMapper::toModel);
  }

  @Override
  public Optional<Product> findByInternalReference(String defaultCode) {

    List<ProductResponse> products =
        gateway.searchRead(

            OdooModels.PRODUCT.nombreModelo(),

            ProductSearchRequest.byInternalReference(defaultCode),

            new TypeReference<>() {}

        );

    return products.stream()
        .findFirst()
        .map(ProductMapper::toModel);
  }

  @Override
  public List<Product> searchByName(String name) {

    List<ProductResponse> products =
        gateway.searchRead(

            OdooModels.PRODUCT.nombreModelo(),

            ProductSearchRequest.byName(name, "es_EC"),

            new TypeReference<>() {}

        );

    return products.stream()
        .map(ProductMapper::toModel)
        .toList();
  }
}