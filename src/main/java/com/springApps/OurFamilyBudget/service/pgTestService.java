package com.springApps.OurFamilyBudget.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springApps.OurFamilyBudget.entity.pgTestObj;
import com.springApps.OurFamilyBudget.repository.pgTestRepository;

@Service
public class pgTestService {

    @Autowired
    pgTestRepository pgTestDaoObj;

    public List<pgTestObj> getAllPgTestData() {
        return pgTestDaoObj.findAll();
    }
}
