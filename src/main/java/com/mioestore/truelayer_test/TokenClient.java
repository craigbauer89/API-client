package com.mioestore.truelayer_test;

import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Component
public class TokenClient {

    private final RestTemplate rest;

    public TokenClient() {
        // Include converters to handle form-encoded requests
        this.rest = new RestTemplate(List.of(
                new org.springframework.http.converter.FormHttpMessageConverter(),
                new org.springframework.http.converter.json.MappingJackson2HttpMessageConverter()
        ));
    }

    public String fetchToken() {
        try {
            // Prepare headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

            // Prepare body
            MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
            body.add("grant_type", "client_credentials");
            body.add("client_id", "custodian-app");
            body.add("client_secret", "secret123");
            body.add("scope", "core-app-id");

            // Log outgoing request
            System.out.println("==== TOKEN REQUEST ====");
            System.out.println("URL: http://localhost:8082/oauth/token");
            System.out.println("Headers: " + headers);
            System.out.println("Body: " + body);

            HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(body, headers);

            // Send request
            ResponseEntity<Map> response =
                    rest.postForEntity("http://localhost:8082/oauth/token", request, Map.class);

            // Log response
            System.out.println("==== TOKEN RESPONSE ====");
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Body: " + response.getBody());

            return response.getBody().get("access_token").toString();
        } catch (org.springframework.web.client.HttpClientErrorException e) {
            // Log error details
            System.out.println("==== HTTP ERROR ====");
            System.out.println("Status code: " + e.getStatusCode());
            System.out.println("Response body: " + e.getResponseBodyAsString());
            throw e;
        } catch (Exception ex) {
            // Log unexpected exceptions
            System.out.println("==== EXCEPTION ====");
            ex.printStackTrace();
            throw ex;
        }
    }
}
