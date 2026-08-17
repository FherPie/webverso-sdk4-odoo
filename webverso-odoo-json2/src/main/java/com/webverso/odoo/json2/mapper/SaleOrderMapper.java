package com.webverso.odoo.json2.mapper;

import com.webverso.odoo.core.model.SaleOrder;
import com.webverso.odoo.json2.response.SaleOrderResponse;

import java.time.LocalDateTime;
import java.util.List;

public final class SaleOrderMapper {

  private SaleOrderMapper() {
  }

  public static SaleOrder toModel(SaleOrderResponse response) {

    Long partnerId = null;
    String partnerName = null;

    if (response.partner_id() instanceof List<?> values
        && values.size() >= 2) {

      partnerId = ((Number) values.get(0)).longValue();
      partnerName = values.get(1).toString();
    }

    return new SaleOrder(

        response.id(),

        response.name(),

        response.state(),

        response.amount_untaxed(),

        response.amount_tax(),

        response.amount_total(),

        partnerId,

        partnerName,

        LocalDateTime.now()

    );
  }
}