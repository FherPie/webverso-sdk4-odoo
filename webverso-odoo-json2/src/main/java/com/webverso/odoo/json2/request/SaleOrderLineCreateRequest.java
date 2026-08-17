package com.webverso.odoo.json2.request;

import java.math.BigDecimal;

public record SaleOrderLineCreateRequest(

    Long product_id,

    BigDecimal product_uom_qty,

    BigDecimal price_unit

) {}