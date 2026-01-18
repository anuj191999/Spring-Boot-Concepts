package com.springboot.Repo;

import com.springboot.Entity.UploadPart;
import com.springboot.Entity.UploadPartId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UploadPartRepository extends JpaRepository<UploadPart, UploadPartId> {
    List<UploadPart> findByUploadIdOrderByPartNumber(String uploadId);
}
