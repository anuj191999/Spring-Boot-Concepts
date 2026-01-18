package com.springboot.Service;

import com.springboot.Dto.RelatedAssetRequest;
import com.springboot.Entity.AssetRelation;
import com.springboot.Repo.AssetRelationRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class AssetRelationService {

    @Autowired
    private AssetRelationRepository assetRelationRepository;

    public AssetRelation relate(RelatedAssetRequest request){

        if(request.getDerivedAssetId().equals(request.getDerivedAssetId())){
            throw new IllegalArgumentException("Asset Can't be related to itself");
        }

        if(assetRelationRepository.existsBySourceIdAndDerivedAssetIdAnAndTenantId(
                request.getSourceAssetId(),request.getDerivedAssetId(),request.getTenantId()
        )){
            throw  new IllegalArgumentException("Relation already exists");
        }


        AssetRelation relation = new AssetRelation();

        relation.setSourceAssetId(request.getSourceAssetId());
        relation.setDerivedAssetId(request.getDerivedAssetId());
        relation.setTenantId(request.getTenantId());
        return assetRelationRepository.save(relation);
    }

    public void unrelate(Long relationId){
        assetRelationRepository.deleteById(relationId);
    }

    public Map<String, List<UUID>> getRelations(UUID assetId){
        List<UUID> derivedAssets=assetRelationRepository
                .findByDerivedAssetId(assetId)
                .stream().map(AssetRelation::getDerivedAssetId)
                .toList();

        List<UUID> sourceAssets=assetRelationRepository
                .findBySourceAssetId(assetId)
                .stream().map(AssetRelation::getSourceAssetId)
                .toList();

        return Map.of(
                "sourceAssets",sourceAssets,
                "derivedAssets",derivedAssets
        );

    }

    @Transactional
    public void cleanupRelations(UUID assetId) {
        assetRelationRepository.deleteBySourceAssetIdOrDerivedAssetId(assetId, assetId);
    }
}
