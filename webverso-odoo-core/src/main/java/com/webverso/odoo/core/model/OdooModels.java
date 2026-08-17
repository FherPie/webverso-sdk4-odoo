package com.webverso.odoo.core.model;

public enum OdooModels implements ModelDefinition {

  PARTNER("res.partner"),

  PRODUCT("product.product"),

  SALE_ORDER("sale.order");

  private final String name;

  OdooModels(String name) {
    this.name = name;
  }


  public String nombreModelo() {
    return name;
  }
}