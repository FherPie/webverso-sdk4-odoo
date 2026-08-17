package com.webverso.odoo.json2.response.dto;

public record PdfResponse(
    String filename,
    String contentBase64,
    String mimeType
) {}