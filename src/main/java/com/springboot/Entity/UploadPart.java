package com.springboot.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="upload_part")
@IdClass(UploadPartId.class)
@Data
public class UploadPart {
    @Id
    private String uploadId;
    @Id
    private int partNumber;

    private String blobPath;
    private boolean uploaded;
}
