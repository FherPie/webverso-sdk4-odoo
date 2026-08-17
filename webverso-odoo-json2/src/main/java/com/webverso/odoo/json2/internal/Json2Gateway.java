package com.webverso.odoo.json2.internal;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.webverso.odoo.core.config.OdooConfiguration;
import com.webverso.odoo.core.exception.OdooException;
import com.webverso.odoo.core.model.PdfDocument;
import com.webverso.odoo.core.request.ReadRequest;
import com.webverso.odoo.json2.domain.Json2Operation;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public final class Json2Gateway {

  private final OdooConfiguration configuration;
  private final HttpClient httpClient;
  private final ObjectMapper objectMapper;

  public Json2Gateway(OdooConfiguration configuration) {

    this.configuration = configuration;

    this.httpClient = HttpClient.newBuilder()
        .connectTimeout(configuration.connectTimeout())
        .build();

    this.objectMapper = new ObjectMapper();
    this.objectMapper.registerModule(new JavaTimeModule());
  }

  public <T> List<T> searchRead(
      String model,
      Object request,
      TypeReference<List<T>> responseType
  ) {

    return execute(
        model,
        Json2Operation.SEARCH_READ,
        request,
        responseType
    );
  }

  public <T> List<T> read(
      String model,
      ReadRequest request,
      TypeReference<List<T>> responseType
  ) {

    return execute(
        model,
        Json2Operation.READ,
        request,
        responseType
    );
  }

  public <T> List<Long> create(
      String model,
      T values
  ) {

    CreateRequest<T> request =
        CreateRequest.single(values);

    return execute(
        model,
        Json2Operation.CREATE,
        request,
        new TypeReference<>() {}
    );
  }


  public <TRequest, TResponse> TResponse createAndRead(
      String model,
      TRequest values,
      Function<Long, ReadRequest> readRequestFactory,
      TypeReference<List<TResponse>> responseType
  ){

    List<Long> ids = create(model, values);

    if (ids.isEmpty()) {
      throw new OdooException("No se pudo crear el registro en Odoo");
    }

    ReadRequest readRequest = readRequestFactory.apply(ids.get(0));

    List<TResponse> responseList = read(model, readRequest, responseType);

    if (responseList.isEmpty()) {
      throw new OdooException("No se pudo leer el registro creado en Odoo");
    }

    return responseList.get(0);
  }

  public Object callMethod(
      String model,
      Json2Operation operation,
      Map<String, List<Long>> ids
  ) {


    return execute(
        model,
        operation,
        ids,
        new TypeReference<>() {}
    );
  }

  public <T> T callMethodByIds(
      String model,
      Json2Operation operation,
      List<Long> ids,  TypeReference<T> responseType
  ) {

    return execute(
        model,
        operation,
        Map.of("ids", ids),
        responseType);
  }


  private <T> T execute(
      String model,
      Json2Operation operation,
      Object request,
      TypeReference<T> responseType
  ) {

    try {

      String url = endpoint(model, operation);

      String body = objectMapper.writeValueAsString(request);

      HttpRequest httpRequest = buildPostRequest(url, body);

      HttpResponse<String> response =
          httpClient.send(
              httpRequest,
              HttpResponse.BodyHandlers.ofString()
          );

      validateResponse(response);

      return objectMapper.readValue(
          response.body(),
          responseType
      );

    } catch (IOException e) {

      throw new OdooException(
          "Error procesando la respuesta de Odoo",
          e
      );

    } catch (InterruptedException e) {

      Thread.currentThread().interrupt();

      throw new OdooException(
          "La comunicación con Odoo fue interrumpida",
          e
      );
    }
  }

  private HttpRequest buildPostRequest(
      String url,
      String body
  ) {

    return HttpRequest.newBuilder()
        .uri(URI.create(url))
        .header("Authorization", "Bearer " + configuration.apiKey())
        .header("X-Odoo-Database", configuration.database())
        .header("Content-Type", "application/json")
        .timeout(configuration.readTimeout())
        .POST(HttpRequest.BodyPublishers.ofString(body))
        .build();
  }

  private void validateResponse(HttpResponse<String> response) {

    if (response.statusCode() >= 200 && response.statusCode() < 300) {
      return;
    }

    throw new OdooException(
        "Error HTTP "
            + response.statusCode()
            + ": "
            + response.body()
    );
  }

  private String endpoint(
      String model,
      Json2Operation operation
  ) {

    return configuration.baseUrl()
        + "/json/2/"
        + model
        + "/"
        + operation.value();
  }



}