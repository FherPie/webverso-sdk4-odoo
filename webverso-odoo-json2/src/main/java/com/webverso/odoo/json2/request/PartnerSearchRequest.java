package com.webverso.odoo.json2.request;

import com.webverso.odoo.json2.domain.Domain;

import java.util.List;

public record PartnerSearchRequest(

    List<Object> domain,

    List<String> fields,

    Integer limit

) {

  public static PartnerSearchRequest byPhone(String phone) {

    return new PartnerSearchRequest(

        Domain.eq("phone", phone),

        List.of(
            "id",
            "name",
            "phone",
            "email"
        ),

        1
    );
  }

  public static PartnerSearchRequest byEmail(String email) {

    return new PartnerSearchRequest(

        Domain.eq("email", email),

        List.of(
            "id",
            "name",
            "phone",
            "email"
        ),

        1
    );
  }


  public static PartnerSearchRequest byName(String name) {

    return new PartnerSearchRequest(

        Domain.ilike("name", name),

        List.of(
            "id",
            "name",
            "phone",
            "email"
        ),

        10
    );
  }


}