package com.springboot.Service;

import com.springboot.Entity.UploadPart;
import com.springboot.Entity.UploadPartId;
import com.springboot.Repo.UploadPartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

import static java.nio.file.StandardOpenOption.CREATE;
import static java.nio.file.StandardOpenOption.TRUNCATE_EXISTING;

@Service
public class BlobService {

    @Autowired
    private UploadPartRepository partRepo;


    public void uploadPart(String uploadId, int partNumber, InputStream in){

        UploadPart part=partRepo.findById(new UploadPartId(uploadId,partNumber))
                .orElseThrow(()->new RuntimeException("Invalid Part"));

        try (OutputStream out = Files.newOutputStream(
                Paths.get(part.getBlobPath()),
                CREATE, TRUNCATE_EXISTING)) {

            in.transferTo(out);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        part.setUploaded(true);
        partRepo.save(part);
    }
}
