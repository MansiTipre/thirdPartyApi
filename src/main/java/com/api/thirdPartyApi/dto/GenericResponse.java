package com.api.thirdPartyApi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GenericResponse {
    private String status;
    private String requestId;
    private String path;
    private String method;
    private String contentType;
    private Object thirdPartyResponse;

    public GenericResponse(String status, String requestId) {
        this.status = status;
        this.requestId = requestId;
    }
}
