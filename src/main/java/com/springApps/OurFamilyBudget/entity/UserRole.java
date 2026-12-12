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
import jakarta.persistence.UniqueConstraint;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
@Entity
@Table(
    name = "user_role",
    uniqueConstraints = @UniqueConstraint(
        name = "uk_user_role_user_household_role",
        columnNames = {"user_id", "household_id", "role_id"}
    )
)
public class UserRole {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    // FK to AppUser — the person who holds the role.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, columnDefinition = "uuid")
    private AppUser user;

    // FK to Household — the household where this role applies.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "household_id", nullable = false, columnDefinition = "uuid")
    private Household household;

    // FK to AppRole (the lookup table) — ADMIN / MEMBER / CHILD.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "role_id", nullable = false)
    private AppRole role;

    @Column(name = "granted_at", nullable = false, columnDefinition = "timestamptz")
    private Instant grantedAt;

    // Nullable: the creator of the household has no one who granted them their admin role.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "granted_by", columnDefinition = "uuid")
    private AppUser grantedBy;
}
