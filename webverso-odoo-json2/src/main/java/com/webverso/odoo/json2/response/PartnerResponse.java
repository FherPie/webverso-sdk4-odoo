package com.webverso.odoo.json2.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record PartnerResponse(

    Long id,

    String name,

    String phone,

    String email

) {}