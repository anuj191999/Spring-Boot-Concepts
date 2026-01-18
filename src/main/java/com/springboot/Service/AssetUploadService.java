package com.springboot.Service;

import com.springboot.Config.UploadProperties;
import com.springboot.Dto.UploadInitiateRequest;
import com.springboot.Dto.UploadInitiateResponse;
import com.springboot.Dto.UploadUri;
import com.springboot.Entity.UploadPart;
import com.springboot.Entity.UploadSession;
import com.springboot.Enum.Status;
import com.springboot.Repo.UploadPartRepository;
import com.springboot.Repo.UploadSessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class AssetUploadService {

    private static final long PART_SIZE=50*1024*1024;
    @Autowired
    private UploadSessionRepository sessionRepo;
    @Autowired
    private UploadPartRepository partRepo;
    @Autowired
    private UploadProperties props;

    /**
     * STEP-1 : Initiate the Upload
     * @param req
     * @return
     * @throws IOException
     */
    public UploadInitiateResponse initiateUpload(UploadInitiateRequest req) throws IOException {
        String uploadId= UUID.randomUUID().toString();
        int totalParts=(int) Math.ceil((double) req.fileSize/PART_SIZE);

        UploadSession session=new UploadSession();

        session.setUploadId(uploadId);
        session.setFileName(req.getFileName());
        session.setFileSize(req.getFileSize());
        session.setMimeType(req.getMimeType());
        session.setTargetPath(req.getTargetPath());
        session.setPartSize(PART_SIZE);
        session.setTotalParts(totalParts);
        session.setCreatedAt(Instant.now());
        session.setExpiresAt(Instant.now().plusSeconds(900));

        sessionRepo.save(session);
        List<UploadUri> uris=new ArrayList<>();

        Path uploadTempDir= Paths.get(props.getTempRoot(),uploadId);
        Files.createDirectories(uploadTempDir);

        for(int i=1;i<=totalParts;i++){
            Path partPath=uploadTempDir.resolve("part_"+i);
            UploadPart part=new UploadPart();
            part.setUploadId(uploadId);
            part.setPartNumber(i);
            part.setBlobPath(partPath.toString());
            part.setUploaded(false);
            partRepo.save(part);

            UploadUri uri=new UploadUri();
            uri.partNumber=i;
            uri.uploadUri="/blob/upload/"+uploadId+"/part/"+i;
            uris.add(uri);
        }

        UploadInitiateResponse response=new UploadInitiateResponse();

        response.setUploadId(uploadId);
        response.setPartSize(PART_SIZE);
        response.setUploadURIs(uris);
        response.setExpiresInSeconds(props.getUrlExpirySeconds());
        return response;

    }

    /**
     * STEP-3 : Complete Upload;
     * @param uploadId
     */
    public void complete(String uploadId) throws IOException {
        UploadSession session=sessionRepo.findById(uploadId)
                .orElseThrow(()-> new RuntimeException("Invalid Upload"));

        if(session.getStatus()!= Status.INITIATED && session.getStatus()!=Status.UPLOADED){
            throw new RuntimeException("Invalid Upload State");
        }

        List<UploadPart> parts=partRepo.findByUploadIdOrderByPartNumber(uploadId);

        if(parts.isEmpty()){
            throw new RuntimeException("No Upload parts found");
        }

        if(parts.stream().anyMatch(p-> !p.isUploaded())){
            throw new RuntimeException("All parts not uploaded");
        }

        Path finalDir= Paths.get(props.getFinalRoot(),session.getTargetPath());
        Files.createDirectories(finalDir);

        Path finalFile=finalDir.resolve(session.getFileName());

        try(OutputStream out=Files.newOutputStream(finalFile, StandardOpenOption.CREATE,StandardOpenOption.TRUNCATE_EXISTING)){
            for(UploadPart part:parts){
                Files.copy(Paths.get(part.getBlobPath()),out);
                Files.delete(Paths.get(part.getBlobPath()));
            }
        }

        Files.deleteIfExists(Paths.get(props.getTempRoot(),uploadId));
        session.setStatus(Status.COMPLETED);
        sessionRepo.save(session);
    }

    private void validatePath(String path) {
        if (path.contains("..")) {
            throw new IllegalArgumentException("Invalid targetPath");
        }
    }
}
