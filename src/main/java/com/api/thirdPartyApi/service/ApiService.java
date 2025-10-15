package com.api.thirdPartyApi.service;

import com.api.thirdPartyApi.dto.GenericResponse;
import com.api.thirdPartyApi.dto.ResponseStructure;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;

public interface ApiService {
    ResponseStructure<GenericResponse> handleRequest(String url,
                                                     String method,
                                                     Object body,
                                                     MediaType contentType);
}
