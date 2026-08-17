package com.webverso.odoo.json2;

import com.webverso.odoo.core.dto.CreatePartnerRequest;
import com.webverso.odoo.core.model.Partner;
import com.webverso.odoo.core.model.Product;
import com.webverso.odoo.json2.request.PartnerCreateRequest;
import com.webverso.odoo.json2.support.AbstractOdooIntegrationTest;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Json2PPartnerClientIntegrationTest extends AbstractOdooIntegrationTest {

  @Test
  void shouldPartnerByPhone() {

    Optional<Partner> product =
        partnertsClient.findByPhone("+593 99 521 5112");

    assertTrue(product.isPresent());
  }

  @Test
  void shouldParnertByEmail() {
    Optional<Partner> product =
        partnertsClient.findByEmail("sdk-test@webverso.local");

    assertTrue(product.isPresent());
  }


  @Test
  void shouldCreatePartner() {

    CreatePartnerRequest request = new CreatePartnerRequest(
        "SDK Test",
        "+593 99 521 5112",
        "sdk-test@webverso.local" );

   Partner partner= partnertsClient.create(request);
    System.out.println("Created partner with ID: " + partner.id());
    assertTrue(partner.id()!=null);
  }
}
