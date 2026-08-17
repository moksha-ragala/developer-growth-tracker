package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.dto.request.GeminiRequest;
import com.moksha.developer_growth_tracker.dto.response.GeminiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.model}")
    private String model;

    private final RestTemplate restTemplate;

    public GeminiService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String askGemini(String prompt) {

        String url =
                "https://generativelanguage.googleapis.com/v1beta/models/"
                        + model
                        + ":generateContent";

        GeminiRequest.Part part =
                new GeminiRequest.Part(prompt);

        GeminiRequest.Content content =
                new GeminiRequest.Content(
                        List.of(part)
                );

        GeminiRequest request =
                new GeminiRequest(
                        List.of(content)
                );

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(
                MediaType.APPLICATION_JSON
        );

        headers.set(
                "x-goog-api-key",
                apiKey
        );

        HttpEntity<GeminiRequest> entity =
                new HttpEntity<>(
                        request,
                        headers
                );

        try {

            ResponseEntity<GeminiResponse> response =
                    restTemplate.exchange(
                            url,
                            HttpMethod.POST,
                            entity,
                            GeminiResponse.class
                    );

            GeminiResponse body =
                    response.getBody();

            if (body == null
                    || body.getCandidates() == null
                    || body.getCandidates().isEmpty()) {

                return "No response received from Gemini.";
            }

            if (body.getCandidates()
                    .get(0)
                    .getContent() == null) {

                return "Gemini returned an empty response.";
            }

            if (body.getCandidates()
                    .get(0)
                    .getContent()
                    .getParts() == null
                    || body.getCandidates()
                    .get(0)
                    .getContent()
                    .getParts()
                    .isEmpty()) {

                return "Gemini returned an empty response.";
            }

            return body.getCandidates()
                    .get(0)
                    .getContent()
                    .getParts()
                    .get(0)
                    .getText();

        } catch (HttpClientErrorException e) {

            System.out.println(
                    "Gemini HTTP Status: "
                            + e.getStatusCode()
            );

            System.out.println(
                    "Gemini Error Response: "
                            + e.getResponseBodyAsString()
            );

            return "Sorry, Gemini AI is currently unavailable.";

        } catch (Exception e) {

            e.printStackTrace();

            return "Sorry, Gemini AI is currently unavailable.";
        }
    }
}