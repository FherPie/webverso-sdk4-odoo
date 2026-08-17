package com.webverso.odoo.json2;

import com.webverso.odoo.core.client.OdooClient;
import com.webverso.odoo.core.model.PdfDocument;
import com.webverso.odoo.json2.support.AbstractOdooIntegrationTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Json2SalesPdfTest extends AbstractOdooIntegrationTest  {

  @Test
  void shouldDownloadQuotationPdf()  {

    PdfDocument pdf =reportClient.downloadQuotationPdf(21L);

    assertNotNull(pdf);

    assertTrue(pdf.content().length > 1000);
    assertNotNull(pdf.content());
    assertEquals("application/pdf", pdf.mimeType());
    assertEquals(
        "%PDF",
        new String(pdf.content(), 0, 4)
    );
  }
}
