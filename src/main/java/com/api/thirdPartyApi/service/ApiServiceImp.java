package com.api.thirdPartyApi.service;

import com.api.thirdPartyApi.dto.GenericResponse;
import com.api.thirdPartyApi.dto.ResponseStructure;
import com.api.thirdPartyApi.helper.WebClientHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class ApiServiceImp implements ApiService {

    private final WebClientHelper webClientHelper;

    public ApiServiceImp(WebClientHelper webClientHelper) {
        this.webClientHelper = webClientHelper;
    }

    public ResponseStructure<GenericResponse> handleRequest(String url,
                                                            String method,
                                                            Object body,
                                                            MediaType contentType) {
        log.info("Handling request to URL: {}, method: {}, contentType: {}, body: {}", url, method, contentType, body);

        Object thirdPartyResponse = webClientHelper.callExternalApi(url, HttpMethod.valueOf(method), body, contentType);
        log.info("Received response from third-party API: {}", thirdPartyResponse);
        GenericResponse genericResponse = new GenericResponse();
        genericResponse.setStatus("success");
        genericResponse.setRequestId(UUID.randomUUID().toString());
        genericResponse.setPath(url);
        genericResponse.setMethod(method);
        genericResponse.setContentType(contentType.toString());
        genericResponse.setThirdPartyResponse(thirdPartyResponse);
        log.info("Constructed GenericResponse: {}", genericResponse);

        ResponseStructure<GenericResponse> responseStructure = new ResponseStructure<>("success", "Request completed", genericResponse);
        log.info("Returning ResponseStructure: {}", responseStructure);

        return responseStructure;
    }
}
