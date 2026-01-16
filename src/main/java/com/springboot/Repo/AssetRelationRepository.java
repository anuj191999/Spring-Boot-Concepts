package com.springboot.Repo;

import com.springboot.Entity.AssetRelation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AssetRelationRepository extends JpaRepository<AssetRelation, Long> {
    boolean existsBySourceIdAndDerivedAssetIdAnAndTenantId(
            UUID sourceId, UUID derivedAssetId, UUID tenantId
    );


    List<AssetRelation> findBySourceAssetId(UUID sourceAssetId);
    List<AssetRelation> findByDerivedAssetId(UUID derivedAssetId);
    void deleteBySourceAssetIdOrDerivedAssetId(UUID sourceAssetId, UUID derivedAssetId);
}
