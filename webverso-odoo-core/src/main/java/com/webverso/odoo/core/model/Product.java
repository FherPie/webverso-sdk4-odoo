package com.webverso.odoo.core.model;

import java.math.BigDecimal;

public record Product(Long id,

                      String name,

                      String defaultCode,

                      BigDecimal listPrice) {

}
