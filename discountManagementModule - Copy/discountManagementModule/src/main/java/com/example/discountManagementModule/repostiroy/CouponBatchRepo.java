package com.example.discountManagementModule.repostiroy;

import com.example.discountManagementModule.models.CouponBatchModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CouponBatchRepo extends JpaRepository<CouponBatchModel, Long> {
}
