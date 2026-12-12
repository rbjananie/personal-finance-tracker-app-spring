package com.springApps.OurFamilyBudget.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "app_role")
public class AppRole {

    // Lookup table — tiny integer PK, no UUID needed.
    @Id
    private Short id;

    @Column(nullable = false, unique = true, length = 20)
    private String code; // ADMIN, MEMBER, CHILD
}
