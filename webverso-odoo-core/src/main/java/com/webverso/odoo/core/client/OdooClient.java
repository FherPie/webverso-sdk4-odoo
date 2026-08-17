package com.webverso.odoo.core.client;

public interface OdooClient {

  PartnersClient partners();

  ProductsClient products();

  SalesClient sales();

  ReportClient reports();
}