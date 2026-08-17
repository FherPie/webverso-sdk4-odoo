package com.webverso.odoo.examples;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class RawJson2Test {

  public static void main(String[] args) throws Exception {
    searchContactById();
  }

  private static  void searchContactById() throws Exception  {

    String baseUrl = "";
    String database = "";
    String apiKey = "";

    HttpClient client = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(10))
        .build();

    // ✅ Envuelto en vals_list como lista
    String json = """
          {
            "ids": [54],
            "fields": [
              "id",
              "name",
              "phone",
              "email"
            ]
          }
          """;


    HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create(baseUrl + "/json/2/res.partner/read"))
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



  private static  void createContact() throws Exception  {

    String baseUrl = "";
    String database = "";
    String apiKey = "";

    HttpClient client = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(10))
        .build();

    // ✅ Envuelto en vals_list como lista
    String json = """
            {
              "vals_list": [
                {
                  "name": "Webverso SDK Test",
                  "phone": "0999999999",
                  "email": "sdk-test@webverso.local"
                }
              ]
            }
            """;


    HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create(baseUrl + "/json/2/res.partner/create"))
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


  private void searchContact() throws Exception {
    String baseUrl = "";
    String database = "";
    String apiKey = "";

    HttpClient client = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(10))
        .build();

    String json = """
                {
                  "domain": [],
                  "fields": ["id", "name"],
                  "limit": 5
                }
                """;

    HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create(baseUrl + "/json/2/res.partner/search_read"))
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