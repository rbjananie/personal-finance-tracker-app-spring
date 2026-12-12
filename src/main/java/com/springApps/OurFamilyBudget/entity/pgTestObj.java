package com.springApps.OurFamilyBudget.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "pgtest")
public class pgTestObj {

    @Id
    private String testvariable;

}
