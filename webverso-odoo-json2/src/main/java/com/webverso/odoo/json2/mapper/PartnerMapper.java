package com.webverso.odoo.json2.mapper;

import com.webverso.odoo.core.model.Partner;
import com.webverso.odoo.json2.response.PartnerResponse;

public final class PartnerMapper {

  private PartnerMapper() {
  }

  public static Partner toModel(PartnerResponse response) {

    if (response == null) {
      return null;
    }

    return new Partner(
        response.id(),
        response.name(),
        response.phone(),
        response.email()
    );
  }
}