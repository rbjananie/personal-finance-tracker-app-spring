package com.springApps.OurFamilyBudget.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springApps.OurFamilyBudget.entity.pgTestObj;

@Repository
public interface pgTestRepository extends JpaRepository<pgTestObj, String> {

    public String findByTestvariable(String testvariable);
    
}
