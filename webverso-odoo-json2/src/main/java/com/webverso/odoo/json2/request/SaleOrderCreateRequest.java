package com.webverso.odoo.json2.request;

import java.time.LocalDate;
import java.util.List;

public record SaleOrderCreateRequest(

    Long partner_id,

    List<List<Object>> order_line,

    LocalDate validity_date,

    String client_order_ref,

    String note

) {}