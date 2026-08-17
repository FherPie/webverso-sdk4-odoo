package com.webverso.odoo.json2.domain;

public enum Json2Operation {

  SEARCH("search"),

  READ("read"),

  SEARCH_READ("search_read"),

  CREATE("create"),

  WRITE("write"),


  WEBVERSO_DOWNLOAD_PDF ("webverso_download_pdf"),


  UNLINK("unlink"),

  ACTION_CONFIRM("action_confirm");

  private final String value;


  Json2Operation(String value) {
    this.value = value;
  }

  public String value() {
    return value;
  }
}