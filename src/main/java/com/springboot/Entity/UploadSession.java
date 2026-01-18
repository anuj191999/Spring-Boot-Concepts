package com.springboot.Entity;

import com.springboot.Enum.Status;
import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;

@Entity
@Table(name="upload_session")
@Data
public class UploadSession {
    @Id
    private String uploadId;

    private String fileName;
    private long fileSize;
    private String mimeType;
    private String targetPath;
    private String tempBlobPath;

    @Enumerated(EnumType.STRING)
    private Status status;
    private int totalParts;
    private long partSize;
    private Instant expiresAt;
    private Instant createdAt;

}
