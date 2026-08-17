package com.webverso.odoo.json2.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.math.BigDecimal;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ProductResponse(

    Long id,

    String name,

    String default_code,

    BigDecimal list_price

) {}