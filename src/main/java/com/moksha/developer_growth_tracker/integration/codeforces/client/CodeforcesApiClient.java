package com.moksha.developer_growth_tracker.integration.codeforces.client;

import com.moksha.developer_growth_tracker.constants.ApiConstants;
import com.moksha.developer_growth_tracker.exception.ExternalApiException;
import com.moksha.developer_growth_tracker.exception.ResourceNotFoundException;
import com.moksha.developer_growth_tracker.integration.codeforces.dto.CodeforcesApiDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class CodeforcesApiClient {

    private final RestTemplate restTemplate;

    public CodeforcesApiClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public CodeforcesApiDto.UserInfo fetchUserInfo(String handle) {

        String url = ApiConstants.CODEFORCES_BASE_URL
                + ApiConstants.CODEFORCES_USER_INFO_ENDPOINT
                + "?handles={handle}";

        try {

            ResponseEntity<CodeforcesApiDto> response =
                    restTemplate.getForEntity(
                            url,
                            CodeforcesApiDto.class,
                            handle
                    );

            CodeforcesApiDto body = response.getBody();

            if (body == null
                    || !"OK".equalsIgnoreCase(body.getStatus())
                    || isEmpty(body.getResult())) {

                throw new ResourceNotFoundException(
                        "Codeforces user not found."
                );
            }

            return body.getResult().get(0);

        } catch (HttpClientErrorException ex) {

            throw new ResourceNotFoundException(
                    "Codeforces user not found."
            );

        } catch (RestClientException ex) {

            throw new ExternalApiException(
                    "Failed to connect to Codeforces API.",
                    ex
            );
        }
    }

    private boolean isEmpty(
            List<CodeforcesApiDto.UserInfo> result) {

        return result == null || result.isEmpty();
    }
}