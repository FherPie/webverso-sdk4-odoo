package com.webverso.odoo.core.factory;

import com.webverso.odoo.core.client.OdooClient;
import com.webverso.odoo.core.config.OdooConfiguration;

public interface OdooClientFactory {

  OdooClient create(OdooConfiguration configuration);

}