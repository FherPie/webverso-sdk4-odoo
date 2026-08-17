package com.webverso.odoo.json2.client;

import com.fasterxml.jackson.core.type.TypeReference;
import com.webverso.odoo.core.client.PartnersClient;
import com.webverso.odoo.core.dto.CreatePartnerRequest;
import com.webverso.odoo.core.exception.OdooException;
import com.webverso.odoo.core.model.OdooModels;
import com.webverso.odoo.core.model.Partner;
import com.webverso.odoo.json2.internal.Json2Gateway;
import com.webverso.odoo.json2.mapper.PartnerMapper;
import com.webverso.odoo.json2.mapper.PartnerRequestMapper;
import com.webverso.odoo.json2.request.PartnerCreateRequest;
import com.webverso.odoo.json2.request.PartnerReadRequest;
import com.webverso.odoo.json2.request.PartnerSearchRequest;
import com.webverso.odoo.json2.response.PartnerResponse;

import java.util.List;
import java.util.Optional;

public final class Json2PartnersClient implements PartnersClient {

  private final Json2Gateway gateway;

  public Json2PartnersClient(Json2Gateway gateway) {
    this.gateway = gateway;
  }

  @Override
  public Optional<Partner> findById(Long id) {



    List<PartnerResponse> partners =
        gateway.read(

            OdooModels.PARTNER.nombreModelo(),

            PartnerReadRequest.byId(id),

            new TypeReference<>() {}

        );

    if (partners.isEmpty()) {
      return Optional.empty();
    }

    return Optional.of(
        PartnerMapper.toModel(partners.get(0))
    );
  }

  @Override
  public Optional<Partner> findByPhone(String phone) {

    PartnerSearchRequest request =
        PartnerSearchRequest.byPhone(phone);

   List<PartnerResponse> result =
        gateway.searchRead(

            OdooModels.PARTNER.nombreModelo(),

            request,

            new TypeReference<>() {}

        );

    if (result == null || result.isEmpty()) {
      return Optional.empty();
    }

    Partner partner =
        PartnerMapper.toModel(
            result.get(0)
        );

    return Optional.of(partner);
  }

  @Override
  public Optional<Partner> findByEmail(String email) {

    PartnerSearchRequest request =
        PartnerSearchRequest.byEmail(email);

    List<PartnerResponse> result =
        gateway.searchRead(

            OdooModels.PARTNER.nombreModelo(),

            request,

            new TypeReference<>() {}

        );

    if (result == null || result.isEmpty()) {
      return Optional.empty();
    }

    Partner partner =
        PartnerMapper.toModel(
            result.get(0)
        );

    return Optional.of(partner);


  }

  @Override
  public Partner create(CreatePartnerRequest request) {

    PartnerCreateRequest partnerRequest =
        PartnerRequestMapper.toRequest(request);

    List<Long> ids =
        gateway.create(
            OdooModels.PARTNER.nombreModelo(),
            partnerRequest
        );

    if (ids.isEmpty()) {
      throw new OdooException(
          "Odoo no devolvió el ID del partner creado"
      );
    }

    return findById(ids.get(0))
        .orElseThrow(() ->
            new OdooException(
                "No fue posible recuperar el partner creado"
            )
        );
  }

  @Override
  public Partner update(Long id, CreatePartnerRequest request) {
    throw new UnsupportedOperationException("Not implemented yet");
  }

  @Override
  public void delete(Long id) {
    throw new UnsupportedOperationException("Not implemented yet");
  }
}