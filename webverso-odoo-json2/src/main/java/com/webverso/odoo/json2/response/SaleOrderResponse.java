package com.webverso.odoo.json2.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.math.BigDecimal;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SaleOrderResponse(

    Long id,

    String name,

    String state,

    BigDecimal amount_untaxed,

    BigDecimal amount_tax,

    BigDecimal amount_total,

    Object partner_id

) {}