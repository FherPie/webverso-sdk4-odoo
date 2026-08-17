package com.webverso.odoo.core.factory;

import java.util.ServiceLoader;

public final class FactoryProvider {

  private FactoryProvider() {
  }


  public static OdooClientFactory getFactory() {
    return ServiceLoader
        .load(OdooClientFactory.class)
        .findFirst()
        .orElseThrow(() ->
            new IllegalStateException(
                "No se encontró una implementación de OdooClientFactory"
            )
        );
  }
}