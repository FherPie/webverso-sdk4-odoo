package com.webverso.odoo.examples;

import com.webverso.odoo.core.factory.OdooClientFactory;

import java.util.ServiceLoader;

public class ServiceLoaderTest {

  public static void main(String[] args) {

    ServiceLoader<OdooClientFactory> loader =
        ServiceLoader.load(OdooClientFactory.class);

    loader.forEach(factory ->
        System.out.println(factory.getClass().getName()));
  }
}