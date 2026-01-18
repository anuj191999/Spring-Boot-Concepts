package com.springboot.Dto;

import lombok.Data;

@Data
public class UploadInitiateRequest {
    public String fileName;
    public long fileSize;
    public String mimeType;
    public String targetPath;
}
