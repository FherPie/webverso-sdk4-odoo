package com.webverso.odoo.json2;

import com.fasterxml.jackson.core.type.TypeReference;
import com.webverso.odoo.json2.request.PartnerSearchRequest;
import com.webverso.odoo.json2.response.PartnerResponse;
import com.webverso.odoo.json2.support.AbstractOdooIntegrationTest;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Json2GatewaySearchReadTest extends AbstractOdooIntegrationTest {

  @Test
  void shouldSearchPartners() {

    List<PartnerResponse> partners =
        gateway.searchRead(

            "res.partner",

            new PartnerSearchRequest(
                List.of(),
                List.of("id", "name"),
                5
            ),

            new TypeReference<>() {}

        );

    assertNotNull(partners);
    assertFalse(partners.isEmpty());
  }
}