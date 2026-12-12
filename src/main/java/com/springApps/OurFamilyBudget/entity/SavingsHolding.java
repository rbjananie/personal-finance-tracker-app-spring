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

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Data
@Entity
@Table(name = "savings_holding")
public class SavingsHolding {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    // FK to Household.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "household_id", nullable = false, columnDefinition = "uuid")
    private Household household;

    // FK to AppUser — whose SIP / FD / Demat / RD this is.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, columnDefinition = "uuid")
    private AppUser user;

    @Column(name = "holding_type", nullable = false, length = 20)
    private String holdingType; // SIP, FD, DEMAT, RD, OTHER

    @Column(nullable = false, length = 100)
    private String label; // e.g. "HDFC Flexi Cap", "ICICI 2yr FD"

    // Widened to (14,2) so Demat totals past 1 crore fit.
    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal amount;

    // True for SIP/RD (monthly contribution), false for FD/DEMAT (lump sum).
    @Column(name = "is_monthly", nullable = false)
    private Boolean isMonthly;

    @Column(name = "started_at")
    private LocalDate startedAt;

    @Column(name = "created_at", nullable = false, columnDefinition = "timestamptz")
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false, columnDefinition = "timestamptz")
    private Instant updatedAt;
}
