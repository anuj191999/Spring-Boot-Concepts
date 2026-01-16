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
