package com.webverso.odoo.core.client;

import com.webverso.odoo.core.model.PdfDocument;

public interface ReportClient {
  PdfDocument downloadQuotationPdf(Long reportId);

}
