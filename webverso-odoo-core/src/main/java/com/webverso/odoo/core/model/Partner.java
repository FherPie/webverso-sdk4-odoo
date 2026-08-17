package com.webverso.odoo.core.model;

public record Partner(
    Long id,
    String name,
    String phone,
    String email
) {}