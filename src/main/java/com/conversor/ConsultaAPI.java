package com.conversor;

import com.google.gson.Gson;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaAPI {

    private static final String API_KEY = "6432eee41093bc4eb39de32d";
    private static final String API_URL = "https://v6.exchangerate-api.com/v6/";

    public TaxasDeCambio obterTaxasDeCambio(String moedaBase) {
        URI uri = URI.create(API_URL + API_KEY + "/latest/" + moedaBase);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(uri)
                .build();

        try {
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(), TaxasDeCambio.class);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Não foi possível obter as taxas de câmbio.", e);
        }
    }
}
