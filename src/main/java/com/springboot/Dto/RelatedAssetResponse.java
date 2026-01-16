package com.springboot.Dto;

import lombok.Data;

import java.util.UUID;

@Data
public class RelatedAssetResponse {
    private Long relationId;
    private UUID sourceAssetId;
    private UUID derivedAssetId;
}
