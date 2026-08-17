package com.webverso.odoo.core.config;


import java.time.Duration;

public record OdooConfiguration(

    String baseUrl,

    String database,

    String apiKey,

    Duration connectTimeout,

    Duration readTimeout

) {}