package com.example.discountManagementModule.controller;

import com.example.discountManagementModule.models.CouponBatchModel;
import com.example.discountManagementModule.services.CouponBatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/coupon")
public class CouponBatchController {

    @Autowired
    private final CouponBatchService couponBatchService;

    public CouponBatchController(CouponBatchService couponBatchService) {
        this.couponBatchService = couponBatchService;
    }

    @PostMapping("/create-coupon")
    public ResponseEntity<String> createBatch(@RequestBody CouponBatchModel batch) {
        couponBatchService.issueCoupon(batch);
        return ResponseEntity.ok("Batch Created");
    }
}
