package com.webverso.odoo.core.client;

import com.webverso.odoo.core.dto.CreatePartnerRequest;
import com.webverso.odoo.core.model.Partner;

import java.util.Optional;

public interface PartnersClient {

  Optional<Partner> findById(Long id);

  Optional<Partner> findByPhone(String phone);

  Optional<Partner> findByEmail(String email);

  Partner create(CreatePartnerRequest request);

  Partner update(Long id, CreatePartnerRequest request);

  void  delete(Long id);
}
