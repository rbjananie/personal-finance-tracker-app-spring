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

import java.util.UUID;

@Data
@Entity
@Table(
    name = "expense_category",
    uniqueConstraints = @UniqueConstraint(
        name = "uk_category_household_name",
        columnNames = {"household_id", "name"}
    )
)
public class ExpenseCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    // FK to Household — nullable means it is a system-wide default category
    // (Groceries, Rent, etc.) visible to every household.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "household_id", columnDefinition = "uuid")
    private Household household;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(name = "color_hex", length = 7)
    private String colorHex;

    @Column(name = "is_system", nullable = false)
    private Boolean isSystem = false;

    @Column(name = "display_order", nullable = false)
    private Short displayOrder;
}
