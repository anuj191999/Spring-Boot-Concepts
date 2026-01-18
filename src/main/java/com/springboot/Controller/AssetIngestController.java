package com.springboot.Controller;

import com.springboot.Dto.UploadInitiateRequest;
import com.springboot.Dto.UploadInitiateResponse;
import com.springboot.Service.AssetUploadService;
import com.springboot.Service.BlobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.io.InputStream;

@RestController
@RequestMapping("/upload")
public class AssetIngestController {

    @Autowired
    private AssetUploadService uploadService;

    @Autowired
    private BlobService blobService;

    /**
     * STEP-1 Initiate the upload
     * @param req
     * @return
     * @throws IOException
     */
    @PostMapping("/initiate")
    public UploadInitiateResponse initiateUpload(@RequestBody UploadInitiateRequest req) throws IOException {
        return uploadService.initiateUpload(req);
    }

    /**
     * STEP-2
     * @param uploadId
     * @param partNumber
     * @param inputStream
     * @return
     * @throws Exception
     */
    @PutMapping("/upload/{uploadId}/part/{partNumber}")
    public ResponseEntity<Void> uploadPart(
            @PathVariable String uploadId,
            @PathVariable int partNumber,
            InputStream inputStream) throws Exception {

        blobService.uploadPart(uploadId, partNumber, inputStream);
        return ResponseEntity.ok().build();
    }

    /**
     * STEP-3
     * @param uploadId
     * @throws Exception
     */
    @PostMapping("/{uploadId}/complete")
    public void completeUpload(@PathVariable String uploadId)
            throws Exception {

        uploadService.complete(uploadId);
    }

}
