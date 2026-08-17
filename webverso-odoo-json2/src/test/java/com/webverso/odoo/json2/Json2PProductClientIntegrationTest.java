package com.webverso.odoo.json2;

import com.webverso.odoo.core.dto.CreatePartnerRequest;
import com.webverso.odoo.core.model.Partner;
import com.webverso.odoo.core.model.Product;
import com.webverso.odoo.json2.support.AbstractOdooIntegrationTest;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Json2PProductClientIntegrationTest extends AbstractOdooIntegrationTest {


  @Test
  void shouldFindProductByInternalReference() {

    Optional<Product> product =
        productsClient.findByInternalReference("FURN_6741");

    assertTrue(product.isPresent());
    assertEquals("FURN_6741", product.get().defaultCode());
  }

  @Test
  void shouldFindProductByName() {

    List<Product> products =
        productsClient.searchByName("Escritorio");
    for (Product product : products) {
      System.out.println("product = " + product);
    }

    assertTrue(!products.isEmpty());
  }


}
