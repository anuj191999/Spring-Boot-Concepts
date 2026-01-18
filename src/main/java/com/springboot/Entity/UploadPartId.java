package com.springboot.Entity;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;


@AllArgsConstructor
@NoArgsConstructor
public class UploadPartId implements Serializable {
    public String uploadId;
    public int partNumber;

}
