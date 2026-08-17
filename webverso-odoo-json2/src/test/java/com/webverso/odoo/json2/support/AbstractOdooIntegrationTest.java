package com.webverso.odoo.json2.support;

import com.webverso.odoo.core.config.OdooConfiguration;
import com.webverso.odoo.json2.client.Json2PartnersClient;
import com.webverso.odoo.json2.client.Json2ProductsClient;
import com.webverso.odoo.json2.client.Json2ReportClient;
import com.webverso.odoo.json2.client.Json2SalesClient;
import com.webverso.odoo.json2.internal.Json2Gateway;
import org.junit.jupiter.api.BeforeEach;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

public abstract class AbstractOdooIntegrationTest {
  protected Json2ProductsClient productsClient;
  protected Json2PartnersClient partnertsClient;
  protected Json2SalesClient salesClient;
  protected Json2ReportClient reportClient;
  protected Json2Gateway gateway;

  @BeforeEach
  void setup() throws IOException {

    Properties properties = new Properties();

    try (InputStream input = getClass()
        .getResourceAsStream("/odoo-test.properties")) {

      properties.load(input);
    }

    OdooConfiguration configuration =
        new OdooConfiguration(

            properties.getProperty("odoo.base-url"),

            properties.getProperty("odoo.database"),

            properties.getProperty("odoo.api-key"),

            Duration.ofSeconds(10),

            Duration.ofSeconds(30)

        );

    gateway = new Json2Gateway(configuration);
    productsClient= new Json2ProductsClient(gateway);
    partnertsClient= new Json2PartnersClient(gateway);
    salesClient= new Json2SalesClient(gateway);
    reportClient= new Json2ReportClient(gateway);
  }
}