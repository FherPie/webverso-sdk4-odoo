package com.webverso.odoo.core.dto;


public record CreatePartnerRequest(
    String name,
    String phone,
    String email
) {

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {

    private String name;
    private String phone;
    private String email;




    public Builder name(String name) {
      this.name = name;
      return this;
    }

    public Builder phone(String phone) {
      this.phone = phone;
      return this;
    }

    public Builder email(String email) {
      this.email = email;
      return this;
    }

    public CreatePartnerRequest build() {

      //Objects.requireNonNull(partnerId, "partnerId es requerido");


      return new CreatePartnerRequest(
          name,
          phone,
          email
      );
    }
  }

}