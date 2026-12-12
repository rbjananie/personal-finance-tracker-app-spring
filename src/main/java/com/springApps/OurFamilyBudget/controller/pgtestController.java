package com.springApps.OurFamilyBudget.controller;
import java.util.List;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springApps.OurFamilyBudget.entity.pgTestObj;
import com.springApps.OurFamilyBudget.service.pgTestService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/pgtest")
public class pgtestController {

    pgtestController(pgTestService pgServiceObj) {
        this.pgServiceObj = pgServiceObj;
    }

    @GetMapping("test-connection")
    public String testPgConnection() {
        return "PostgreSQL connection test successful!";
    }

    @Autowired
    pgTestService pgServiceObj;

    @GetMapping("sampleData")
    public List<pgTestObj> getpgTestData() {
        return pgServiceObj.getAllPgTestData();
    }
}
