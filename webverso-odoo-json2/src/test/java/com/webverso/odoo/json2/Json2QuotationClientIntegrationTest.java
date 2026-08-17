package com.webverso.odoo.json2;

import com.webverso.odoo.core.dto.CreateQuotationRequest;
import com.webverso.odoo.core.dto.QuotationLineRequest;
import com.webverso.odoo.core.model.SaleOrder;
import com.webverso.odoo.json2.support.AbstractOdooIntegrationTest;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Json2QuotationClientIntegrationTest extends AbstractOdooIntegrationTest {

  @Test
  void shouldCreateQuotation() {

    CreateQuotationRequest  createQuotationRequest = CreateQuotationRequest.builder()
        .partnerId(1L)
        .validityDate(null)
        .customerReference("REF-001")
        .notes("This is a test quotation")
        .addLine(new QuotationLineRequest(2L, new BigDecimal(2), new BigDecimal(100.0)))
        .addLine(new QuotationLineRequest(2L, new BigDecimal(1),  new BigDecimal(200.0)))
        .build();

        SaleOrder salesorder= salesClient.createQuotation(createQuotationRequest);
      System.out.println("Created quotation with ID: " + salesorder.id());
        assertTrue(salesorder.id() != null);
  }

  @Test
  void shouldCreateQuotation2() {

    CreateQuotationRequest  createQuotationRequest = CreateQuotationRequest.builder()
        .partnerId(1L)
        .validityDate(null)
        .customerReference("REF-001")
        .notes("This is a test quotation")
        .addLine(new QuotationLineRequest(2L, new BigDecimal(2), new BigDecimal(100.0)))
        .addLine(new QuotationLineRequest(2L, new BigDecimal(1),  new BigDecimal(200.0)))
        .build();

    SaleOrder salesorder= salesClient.createQuotation(createQuotationRequest);
    System.out.println("Created quotation with ID: " + salesorder.id());
    assertTrue(salesorder.id() != null);
  }




  @Test
  void shouldConfirmQuotation() {

  //  SaleOrder salesorder= salesClient.confirm(28L);
   // System.out.println("Confirmed quotation with ID: " + salesorder.id());
    //assertTrue(salesorder.id() != null);
  }

}
