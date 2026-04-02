package com.example.discountManagementModule.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;


import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "coupon_generation")
@Data
public class CouponBatchModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate issueDate;

    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate expiryDate;

    private int batchSize;

    private int percentOff;


    @OneToMany(mappedBy = "couponBatch", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CouponModel> coupons = new ArrayList<>();



}
