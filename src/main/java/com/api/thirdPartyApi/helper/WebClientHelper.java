package com.api.thirdPartyApi.helper;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@Slf4j
public class WebClientHelper {

    private final WebClient webClient = WebClient.builder().build();

    public Object callExternalApi(String url, HttpMethod method,
                                  Object body, MediaType contentType) {
        log.info("Preparing {} request to URL: {}, contentType: {}, body: {}", method, url, contentType, body);

        WebClient.RequestBodySpec requestSpec = webClient.method(method)
                .uri(url)
                .headers(headers -> headers.setContentType(contentType));

        if (body != null) {
            log.info("Setting request body: {}", body);
            requestSpec.body(BodyInserters.fromValue(body));
        }


        return requestSpec.retrieve()
                .bodyToMono(Object.class)
                .block();
    }
}