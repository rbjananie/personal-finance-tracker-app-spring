package com.springApps.OurFamilyBudget.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
@Entity
@Table(name = "import_batch")
public class ImportBatch {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    // FK to Household.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "household_id", nullable = false, columnDefinition = "uuid")
    private Household household;

    // FK to AppUser — the admin/member who uploaded the ZIP.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "imported_by_user_id", nullable = false, columnDefinition = "uuid")
    private AppUser importedBy;

    @Column(name = "file_name", nullable = false, length = 255)
    private String fileName;

    @Column(name = "file_size_bytes", nullable = false)
    private Long fileSizeBytes;

    @Column(name = "source_type", nullable = false, length = 30)
    private String sourceType; // e.g. GOOGLE_TAKEOUT_GPAY

    @Column(name = "row_count", nullable = false)
    private Integer rowCount;

    @Column(nullable = false, length = 20)
    private String status; // PENDING, COMPLETED, FAILED, UNDONE

    @Column(name = "error_log", columnDefinition = "text")
    private String errorLog;

    @Column(name = "imported_at", nullable = false, columnDefinition = "timestamptz")
    private Instant importedAt;
}
