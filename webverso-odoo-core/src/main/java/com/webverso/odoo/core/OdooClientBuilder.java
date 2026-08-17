package com.webverso.odoo.core;

import com.webverso.odoo.core.client.OdooClient;
import com.webverso.odoo.core.config.OdooConfiguration;
import com.webverso.odoo.core.factory.FactoryProvider;

import java.time.Duration;
import java.util.Objects;

public class OdooClientBuilder {


  private String baseUrl;

  private String database;

  private String apiKey;


  private Duration connectTimeout =
      Duration.ofSeconds(10);


  private Duration readTimeout =
      Duration.ofSeconds(30);



  private OdooClientBuilder() {

  }



  public static OdooClientBuilder create(){

    return new OdooClientBuilder();

  }



  public OdooClientBuilder baseUrl(String baseUrl){

    this.baseUrl = baseUrl;

    return this;

  }



  public OdooClientBuilder database(String database){

    this.database = database;

    return this;

  }



  public OdooClientBuilder apiKey(String apiKey){

    this.apiKey = apiKey;

    return this;

  }



  public OdooClientBuilder connectTimeout(Duration timeout){

    this.connectTimeout = timeout;

    return this;

  }



  public OdooClientBuilder readTimeout(Duration timeout){

    this.readTimeout = timeout;

    return this;

  }




  public OdooClient build(){


    validate();


    OdooConfiguration configuration =
        new OdooConfiguration(
            baseUrl,
            database,
            apiKey,
            connectTimeout,
            readTimeout
        );


    return FactoryProvider
        .getFactory()
        .create(configuration);

  }



  private void validate(){

    Objects.requireNonNull(
        baseUrl,
        "baseUrl es requerido"
    );


    Objects.requireNonNull(
        database,
        "database es requerido"
    );


    Objects.requireNonNull(
        apiKey,
        "apiKey es requerido"
    );

  }

}