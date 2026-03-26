package com.example.testeparaasaulas.APIRelatedStuff.TestRequests;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpRequestHandler {
    private static String urlDosPosts = "http://localhost:8080/post";
    public static void main(String[] args) throws IOException, InterruptedException {
        HttpClient client = HttpClient.newHttpClient();

        String JsonBody = """
                {
                "title":"caio123"
                }
                """;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlDosPosts))
                .header("Content-Type","application/json")
                .POST(HttpRequest.BodyPublishers.ofString(JsonBody))
                .build();

        HttpResponse<String> response = client.send(request,
                HttpResponse.BodyHandlers.ofString());

        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response Body: " + response.body());
    }
}














