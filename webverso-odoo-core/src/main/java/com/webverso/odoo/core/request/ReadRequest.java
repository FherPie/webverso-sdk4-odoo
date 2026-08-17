package com.webverso.odoo.core.request;

import java.util.List;

public interface ReadRequest {

  List<Long> ids();

  List<String> fields();
}