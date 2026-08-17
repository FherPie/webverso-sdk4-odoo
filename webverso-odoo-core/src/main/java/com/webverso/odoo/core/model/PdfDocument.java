package com.webverso.odoo.core.model;

public record PdfDocument(
    String filename,
    byte[] content,
    String mimeType
) {}