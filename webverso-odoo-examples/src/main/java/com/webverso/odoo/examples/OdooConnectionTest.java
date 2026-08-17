package com.webverso.odoo.examples;

import com.webverso.odoo.core.client.OdooClient;
import com.webverso.odoo.core.OdooClientBuilder;

public class OdooConnectionTest {

  public static void main(String[] args) {

    OdooClient client = OdooClientBuilder
        .create()
        .baseUrl("")
        .database("")
        .apiKey("")
        .build();

    System.out.println("Cliente creado correctamente: " + client);
  }
}