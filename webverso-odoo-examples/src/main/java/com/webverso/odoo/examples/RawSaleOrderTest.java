package com.webverso.odoo.examples;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class RawSaleOrderTest {

  public static void main(String[] args) throws Exception {

    readOrder();
  }

  private static void readOrder() throws Exception{
    String baseUrl = "";
    String database = "";
    String apiKey = "";

    HttpClient client = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(10))
        .build();

    String json = """
              {
                "ids": [27],
                "fields": [
                  "id",
                  "name",
                  "state",
                  "amount_untaxed",
                  "amount_tax",
                  "amount_total",
                  "partner_id"
                ]
              }
                """;

    HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create(baseUrl + "/json/2/sale.order/read"))
        .header("Authorization", "Bearer " + apiKey)
        .header("X-Odoo-Database", database)
        .header("Content-Type", "application/json")
        .POST(HttpRequest.BodyPublishers.ofString(json))
        .build();

    HttpResponse<String> response = client.send(
        request,
        HttpResponse.BodyHandlers.ofString()
    );

    System.out.println("Status: " + response.statusCode());
    System.out.println(response.body());

  }


  private static void createOrder () throws Exception{
    String baseUrl = "";
    String database = "";
    String apiKey = "";

    HttpClient client = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(10))
        .build();

    String json = """
                {
                  "vals_list": [
                    {
                      "partner_id": 54,
                      "order_line": [
                        [0, 0, {
                          "product_id": 1,
                          "product_uom_qty": 2
                        }]
                      ]
                    }
                  ]
                }
                """;

    HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create(baseUrl + "/json/2/sale.order/create"))
        .header("Authorization", "Bearer " + apiKey)
        .header("X-Odoo-Database", database)
        .header("Content-Type", "application/json")
        .POST(HttpRequest.BodyPublishers.ofString(json))
        .build();

    HttpResponse<String> response = client.send(
        request,
        HttpResponse.BodyHandlers.ofString()
    );

    System.out.println("Status: " + response.statusCode());
    System.out.println(response.body());

  }
}
