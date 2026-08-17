package com.moksha.developer_growth_tracker.integration.leetcode.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.moksha.developer_growth_tracker.constants.ApiConstants;
import com.moksha.developer_growth_tracker.exception.ExternalApiException;
import com.moksha.developer_growth_tracker.integration.leetcode.dto.GraphQLRequest;
import com.moksha.developer_growth_tracker.integration.leetcode.dto.GraphQLResponse;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class LeetcodeApiClient {

    private static final String PROFILE_QUERY = """
query getUserProfile($username: String!) {

  matchedUser(username: $username) {

    submitStats {
      acSubmissionNum {
        difficulty
        count
      }
    }

    badges {
      id
    }

    profile {
      ranking
      reputation
    }

  }
}
""";

    private final RestTemplate restTemplate;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public LeetcodeApiClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public GraphQLResponse fetchUser(String username) {

        try {

            Map<String, Object> variables = new HashMap<>();
            variables.put("username", username);

            GraphQLRequest request =
                    new GraphQLRequest(PROFILE_QUERY, variables);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setAccept(List.of(MediaType.APPLICATION_JSON));

            HttpEntity<GraphQLRequest> entity =
                    new HttpEntity<>(request, headers);

            ResponseEntity<String> response =
                    restTemplate.exchange(
                            ApiConstants.LEETCODE_GRAPHQL_URL,
                            HttpMethod.POST,
                            entity,
                            String.class
                    );

            System.out.println("\n================ RAW LEETCODE RESPONSE ================");
            System.out.println(response.getBody());
            System.out.println("=======================================================\n");

            if (response.getBody() == null || response.getBody().isBlank()) {
                throw new ExternalApiException(
                        "Empty response received from LeetCode."
                );
            }

            GraphQLResponse graphQLResponse =
                    objectMapper.readValue(
                            response.getBody(),
                            GraphQLResponse.class
                    );

            return graphQLResponse;

        } catch (Exception ex) {

            ex.printStackTrace();

            throw new ExternalApiException(
                    "Unable to fetch LeetCode profile for user: " + username,
                    ex
            );
        }
    }
}