package com.webverso.odoo.json2;

import com.webverso.odoo.core.client.OdooClient;
import com.webverso.odoo.core.config.OdooConfiguration;
import com.webverso.odoo.core.factory.OdooClientFactory;

public class Json2OdooClientFactory
    implements OdooClientFactory {


  @Override
  public OdooClient create(
      OdooConfiguration configuration
  ){

    return new Json2OdooClient(configuration);

  }

}