package com.springboot.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Entity
@Data
@Table(
        name="asset_relation",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"source_asset_id", "derived_asset_id", "tenant_id"}
                )
        }
)
public class AssetRelation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="source_asset_id",nullable=false)
    private UUID sourceAssetId;

    @Column(name = "tenant_id", nullable = false)
    private UUID derivedAssetId;

    @Column(name="created_by")
    private UUID tenantId;

    @Column(name="created_at",nullable=false)
    private Instant createdAt=Instant.now();
}

/**
 Asset Relation Table

 CREATE TABLE asset_relation (
     id BIGSERIAL PRIMARY KEY,

     source_asset_id UUID NOT NULL,
     derived_asset_id UUID NOT NULL,

     tenant_id UUID NOT NULL,
     created_by VARCHAR(100),
     created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

     CONSTRAINT uq_asset_relation UNIQUE
     (source_asset_id, derived_asset_id, tenant_id),

     -- FK for source asset
     CONSTRAINT fk_source_asset
     FOREIGN KEY (source_asset_id)
     REFERENCES asset_metadata(asset_id)
     ON DELETE CASCADE,

     -- FK for derived asset
     CONSTRAINT fk_derived_asset
     FOREIGN KEY (derived_asset_id)
     REFERENCES asset_metadata(asset_id)
     ON DELETE CASCADE
 );

 */
