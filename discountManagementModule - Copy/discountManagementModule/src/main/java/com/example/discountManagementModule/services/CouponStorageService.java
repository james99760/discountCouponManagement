package com.example.discountManagementModule.services;

import com.example.discountManagementModule.models.CouponModel;
import com.example.discountManagementModule.repostiroy.CouponStorageRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CouponStorageService {

    @Autowired
    CouponStorageRepo couponStorageRepo;

    public void storeCoupon(CouponModel couponStorageModel){
       couponStorageRepo.save(couponStorageModel);
    }

}
