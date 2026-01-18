package com.springboot.Dto;

import lombok.Data;

import java.util.List;

@Data
public class UploadInitiateResponse {
    public String uploadId;
    public long partSize;
    public List<UploadUri> uploadURIs;
    public long expiresInSeconds;
}
