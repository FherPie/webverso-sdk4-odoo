package com.webverso.odoo.core.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SaleOrder(Long id,

                        String number,

                        String state,

                        BigDecimal amountUntaxed,

                        BigDecimal amountTax,

                        BigDecimal amountTotal,

                        Long partnerId,

                        String partnerName,

                        LocalDateTime createdAt) {
}
