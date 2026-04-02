package com.example.discountManagementModule.services;

import com.example.discountManagementModule.models.InsuranceManagementModel;
import com.example.discountManagementModule.repostiroy.InsuranceManagementRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InsuranceManagementService {

    @Autowired
    InsuranceManagementRepo insuranceManagementRepo;

    public void createInsurance(InsuranceManagementModel insuranceManagementModel){
        insuranceManagementRepo.save(insuranceManagementModel);
    }
}
