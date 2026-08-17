package com.webverso.odoo.json2.client;

import com.fasterxml.jackson.core.type.TypeReference;
import com.webverso.odoo.core.client.SalesClient;
import com.webverso.odoo.core.dto.CreateQuotationRequest;
import com.webverso.odoo.core.exception.OdooException;
import com.webverso.odoo.core.model.OdooModels;
import com.webverso.odoo.core.model.PdfDocument;
import com.webverso.odoo.core.model.SaleOrder;
import com.webverso.odoo.json2.domain.Json2Operation;
import com.webverso.odoo.json2.internal.Json2Gateway;
import com.webverso.odoo.json2.mapper.SaleOrderMapper;
import com.webverso.odoo.json2.mapper.SaleOrderRequestMapper;
import com.webverso.odoo.json2.request.SaleOrderCreateRequest;
import com.webverso.odoo.json2.request.SaleOrderReadRequest;
import com.webverso.odoo.json2.response.SaleOrderResponse;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class Json2SalesClient implements SalesClient {

  private final Json2Gateway gateway;

  public Json2SalesClient(Json2Gateway gateway) {
    this.gateway = gateway;
  }



  @Override
  public SaleOrder createQuotation(CreateQuotationRequest request) {

    SaleOrderCreateRequest createRequest =
        SaleOrderRequestMapper.toRequest(request);

    List<Long> ids =
        gateway.create(
            OdooModels.SALE_ORDER.nombreModelo(),
            createRequest
        );

    if (ids.isEmpty()) {
      throw new OdooException(
          "Odoo no devolvió el ID de la cotización creada"
      );
    }

    return findById(ids.get(0))
        .orElseThrow(() ->
            new OdooException(
                "No fue posible recuperar la cotización creada"
            )
        );
  }

  @Override
  public SaleOrder confirm(Long quotationId) {

    gateway.callMethod(
        OdooModels.SALE_ORDER.nombreModelo(),
        Json2Operation.ACTION_CONFIRM,
        Map.of("ids", List.of(quotationId))
    );

    return findById(quotationId)
        .orElseThrow(() ->
            new OdooException(
                "No se pudo obtener la cotización confirmada: "
                    + quotationId
            )
        );
  }


  @Override
  public Optional<SaleOrder> findById(Long id) {

    List<SaleOrderResponse> orders =
        gateway.read(

            OdooModels.SALE_ORDER.nombreModelo(),

            SaleOrderReadRequest.byId(id),

            new TypeReference<>() {}

        );

    if (orders.isEmpty()) {
      return Optional.empty();
    }

    return Optional.of(
        SaleOrderMapper.toModel(orders.get(0))
    );
  }

  @Override
  public Optional<SaleOrder> findByName(String quotationNumber) {
    throw new UnsupportedOperationException();
  }

  @Override
  public SaleOrder cancel(Long id) {
    throw new UnsupportedOperationException();
  }


  @Override
  public String generatePaymentLink(Long quotationId) {
    return "";
  }
}