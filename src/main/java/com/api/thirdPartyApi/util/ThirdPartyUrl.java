package com.api.thirdPartyApi.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class ThirdPartyUrl {

    public String extractThirdPartyUrl(String body) {
        if (body == null || !body.contains("thirdPartyUrl")) {
            log.info("Body is null or does not contain 'thirdPartyUrl'. " +
                    "Using default URL: https://jsonplaceholder.typicode.com/posts");

            return "https://jsonplaceholder.typicode.com/posts";
        }
        int idx = body.indexOf("thirdPartyUrl");
        int start = body.indexOf("\"", idx + 14) + 1;
        int end = body.indexOf("\"", start);
        if (start <= 0 || end <= start) {
            log.info("Could not extract 'thirdPartyUrl' properly from body. Using default URL: https://jsonplaceholder.typicode.com/posts");
            return "https://jsonplaceholder.typicode.com/posts";
        }

        String extractedUrl = body.substring(start, end);
        log.info("Extracted thirdPartyUrl from body: {}", extractedUrl);
        return body.substring(start, end);
    }
}
