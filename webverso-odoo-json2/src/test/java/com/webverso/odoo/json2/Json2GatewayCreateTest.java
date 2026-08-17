package com.webverso.odoo.json2;

import com.webverso.odoo.json2.request.PartnerCreateRequest;
import com.webverso.odoo.json2.support.AbstractOdooIntegrationTest;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Json2GatewayCreateTest extends AbstractOdooIntegrationTest {

  @Test
  void shouldCreatePartner() {

    PartnerCreateRequest request =
        new PartnerCreateRequest(

            "SDK Test " + System.currentTimeMillis(),

            "0999999999",

            "integration@test.local"

        );

    List<Long> ids =
        gateway.create(
            "res.partner",
            request
        );

    assertNotNull(ids);
    assertEquals(1, ids.size());
    assertTrue(ids.get(0) > 0);
  }
}