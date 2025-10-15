package com.api.thirdPartyApi.controller;

import com.api.thirdPartyApi.dto.GenericResponse;
import com.api.thirdPartyApi.dto.ResponseStructure;
import com.api.thirdPartyApi.service.ApiService;
import com.api.thirdPartyApi.util.ThirdPartyUrl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@Slf4j
public class ApiController {

    private final ApiService apiService;
    @Autowired
    private ThirdPartyUrl thirdPartyUrl;

    public ApiController(ApiService apiService) {
        this.apiService = apiService;
    }

    @RequestMapping(value = "/call", method = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
    public ResponseEntity<ResponseStructure<GenericResponse>> callExternalApi(
            @RequestBody(required = false) String body,
            HttpServletRequest request
    ) {
        log.info("Incoming request: method={}, path={}, contentType={}, body={}",
                request.getMethod(), request.getRequestURI(), request.getContentType(), body);

        String actualContentType = (request.getContentType() == null || request.getContentType().isBlank()) ? "application/json" : request.getContentType();
        MediaType mediaType = MediaType.parseMediaType(actualContentType);

        String url = thirdPartyUrl.extractThirdPartyUrl(body);

        log.info("Calling third-party URL: {} with MediaType: {}", url, mediaType);

        ResponseStructure<GenericResponse> response = apiService.handleRequest(url, request.getMethod(),
                                                                body, mediaType);
        log.info("Response: status={}, requestId={}", response.getStatus(), response.getData().getRequestId());
        return ResponseEntity.ok(response);
    }
}
