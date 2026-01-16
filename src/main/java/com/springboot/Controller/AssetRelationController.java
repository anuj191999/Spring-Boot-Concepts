package com.springboot.Controller;

import com.springboot.Dto.RelatedAssetRequest;
import com.springboot.Dto.RelatedAssetResponse;
import com.springboot.Entity.AssetRelation;
import com.springboot.Service.AssetRelationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/asset-relations")
public class AssetRelationController {

    @Autowired
    private  AssetRelationService assetRelationService;

    @PostMapping
    public RelatedAssetResponse relate(@RequestBody RelatedAssetRequest relatedAssetRequest) {

        AssetRelation assetRelation =assetRelationService.relate(relatedAssetRequest);
        RelatedAssetResponse relatedAssetResponse = new RelatedAssetResponse();
        relatedAssetResponse.setRelationId(assetRelation.getId());
        relatedAssetResponse.setSourceAssetId(assetRelation.getSourceAssetId());
        relatedAssetResponse.setDerivedAssetId(assetRelation.getDerivedAssetId());

        return relatedAssetResponse;
    }
    @GetMapping("/assetId")
    public ResponseEntity<?> getRelations(@PathVariable UUID assetId) {
        return ResponseEntity.ok(assetRelationService.getRelations(assetId));
    }

    public ResponseEntity<?> unRelate(@PathVariable Long relationId) {
        assetRelationService.unrelate(relationId);
        return ResponseEntity.ok(Map.of("Message","Asset Relation Remove")).build();

    }
}

/*
 Request Payload

 {
  "sourceAssetId": "11111111-1111-1111-1111-111111111111",
  "derivedAssetId": "22222222-2222-2222-2222-222222222222",
  "tenantId": "aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa",

}

{
  "sourceAssetId": "11111111-1111-1111-1111-111111111111",
  "derivedAssetId": "33333333-3333-3333-3333-333333333333",
  "tenantId": "aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa",
  "createdBy": "anuj.choubey"
}

Response

{
  "sourceAssets": [],
  "derivedAssets": [
    "22222222-2222-2222-2222-222222222222",
    "33333333-3333-3333-3333-333333333333",
    "44444444-4444-4444-4444-444444444444",
    "55555555-5555-5555-5555-555555555555"
  ]
}

 */
