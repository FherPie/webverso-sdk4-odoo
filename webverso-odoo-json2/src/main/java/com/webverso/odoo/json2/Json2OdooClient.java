package com.webverso.odoo.json2;

import com.webverso.odoo.core.client.*;
import com.webverso.odoo.core.config.OdooConfiguration;
import com.webverso.odoo.json2.client.Json2PartnersClient;
import com.webverso.odoo.json2.client.Json2ProductsClient;
import com.webverso.odoo.json2.client.Json2ReportClient;
import com.webverso.odoo.json2.client.Json2SalesClient;
import com.webverso.odoo.json2.internal.Json2Gateway;

public final class Json2OdooClient implements OdooClient {

  private final PartnersClient partnersClient;
  private final ProductsClient productsClient;
  private final SalesClient salesClient;
  private final ReportClient reports;

  public Json2OdooClient(OdooConfiguration configuration) {

    Json2Gateway executor = new Json2Gateway(configuration);

    this.partnersClient = new Json2PartnersClient(executor);
    this.productsClient = new Json2ProductsClient(executor);
    this.salesClient = new Json2SalesClient(executor);
    this.reports = new Json2ReportClient(executor);
  }

  @Override
  public PartnersClient partners() {
    return partnersClient;
  }

  @Override
  public ProductsClient products() {
    return productsClient;
  }

  @Override
  public SalesClient sales() {
    return salesClient;
  }

  @Override
  public ReportClient reports() {
    return reports;
  }
}