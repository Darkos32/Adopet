package br.com.alura.client;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.Gson;

public class ClientHTTP {
    HttpClient client = HttpClient.newHttpClient();

    public HttpResponse<String> handleRequest(String uri, String method, Object body)
            throws IOException, InterruptedException {
        Gson jsonParser = new Gson();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(uri))
                .header("Content-Type", "application/json")
                .method(method, HttpRequest.BodyPublishers.ofString(jsonParser.toJson(body).toString()))
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(HttpRequest.BodyPublishers.ofString(jsonParser.toJson(body).toString()));
        return response;
    }

}
