package com.springboot.Dto;
import lombok.Data;

import java.util.UUID;

@Data
public class RelatedAssetRequest {
    private UUID sourceAssetId;
    private UUID derivedAssetId;
    private UUID tenantId;
}
