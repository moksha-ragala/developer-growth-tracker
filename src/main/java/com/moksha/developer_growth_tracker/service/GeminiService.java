package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.dto.GeminiRequest;
import com.moksha.developer_growth_tracker.dto.GeminiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate =
            new RestTemplate();

    public String askGemini(String prompt) {

        String url =
                "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key="
                        + apiKey;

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

        HttpHeaders headers =
                new HttpHeaders();

        headers.setContentType(
                MediaType.APPLICATION_JSON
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

            return body.getCandidates()
                    .get(0)
                    .getContent()
                    .getParts()
                    .get(0)
                    .getText();

        } catch (Exception e) {

            e.printStackTrace();

            return "Sorry, Gemini AI is currently unavailable.";
        }
    }
}