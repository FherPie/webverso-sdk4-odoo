package com.webverso.odoo.core.client;

import com.webverso.odoo.core.dto.CreatePartnerRequest;
import com.webverso.odoo.core.dto.CreateQuotationRequest;
import com.webverso.odoo.core.model.Partner;
import com.webverso.odoo.core.model.PdfDocument;
import com.webverso.odoo.core.model.SaleOrder;

import java.util.Optional;

public interface SalesClient {

  SaleOrder createQuotation(CreateQuotationRequest request);

  Optional<SaleOrder> findById(Long id);

  Optional<SaleOrder> findByName(String quotationNumber);

  SaleOrder confirm(Long id);

  SaleOrder cancel(Long id);


  String generatePaymentLink(Long quotationId);

}


