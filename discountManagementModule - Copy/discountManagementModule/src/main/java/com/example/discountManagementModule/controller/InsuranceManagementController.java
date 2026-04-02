package com.example.discountManagementModule.controller;

import com.example.discountManagementModule.models.InsuranceManagementModel;
import com.example.discountManagementModule.services.InsuranceManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ins-manage")
public class InsuranceManagementController {

    @Autowired
    InsuranceManagementService insuranceManagementService;

    @PostMapping("/create-insurance")
    public ResponseEntity<String> createInsurance(@RequestBody InsuranceManagementModel insuranceManagementModel){
        insuranceManagementService.createInsurance(insuranceManagementModel);
        return ResponseEntity.ok("Insurance Create Successfully");
    }
}
