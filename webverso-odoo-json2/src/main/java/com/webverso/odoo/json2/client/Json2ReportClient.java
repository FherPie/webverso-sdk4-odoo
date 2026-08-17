package com.webverso.odoo.json2.client;


import com.fasterxml.jackson.core.type.TypeReference;
import com.webverso.odoo.core.client.ReportClient;
import com.webverso.odoo.core.model.PdfDocument;
import com.webverso.odoo.json2.domain.Json2Operation;
import com.webverso.odoo.json2.response.dto.PdfResponse;
import com.webverso.odoo.json2.internal.Json2Gateway;

import java.util.Base64;
import java.util.List;

public class Json2ReportClient implements ReportClient {

  private final Json2Gateway gateway;

  public Json2ReportClient(Json2Gateway gateway) {
    this.gateway = gateway;
  }

  @Override
  public PdfDocument downloadQuotationPdf(Long quotationId) {

    PdfResponse response =  gateway.callMethodByIds(
        "sale.order",
        Json2Operation.WEBVERSO_DOWNLOAD_PDF,
        List.of(quotationId), new TypeReference<>(){}
    );

    return new PdfDocument(
        response.filename(),
        Base64.getDecoder().decode(response.contentBase64()),
        response.mimeType()
    );
  }
}