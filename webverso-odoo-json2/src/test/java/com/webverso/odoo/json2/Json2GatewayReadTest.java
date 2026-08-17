package com.webverso.odoo.json2;

import com.fasterxml.jackson.core.type.TypeReference;
import com.webverso.odoo.core.model.Product;
import com.webverso.odoo.json2.client.Json2ProductsClient;
import com.webverso.odoo.json2.request.PartnerReadRequest;
import com.webverso.odoo.json2.response.PartnerResponse;
import com.webverso.odoo.json2.support.AbstractOdooIntegrationTest;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class Json2GatewayReadTest extends AbstractOdooIntegrationTest {

  @Test
  void shouldReadPartnerById() {

    List<PartnerResponse> partners =
        gateway.read(

            "res.partner",

            PartnerReadRequest.byId(51l),

            new TypeReference<>() {}

        );

    assertEquals(1, partners.size());
    assertEquals(51L, partners.get(0).id());
  }


  @Test
  void shouldFindProductByInternalReference() {

    Optional<Product> product =
        productsClient.findByInternalReference("FURN_6741");

    assertTrue(product.isPresent());
    assertEquals("FURN_6741", product.get().defaultCode());
  }
  
  
}