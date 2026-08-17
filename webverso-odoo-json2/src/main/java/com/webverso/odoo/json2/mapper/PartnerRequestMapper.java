package com.webverso.odoo.json2.mapper;

import com.webverso.odoo.core.dto.CreatePartnerRequest;
import com.webverso.odoo.json2.request.PartnerCreateRequest;

public final class PartnerRequestMapper {

  private PartnerRequestMapper() {
  }

  public static PartnerCreateRequest toRequest(
      CreatePartnerRequest request
  ) {

    return new PartnerCreateRequest(
        request.name(),
        request.phone(),
        request.email()
    );
  }
}