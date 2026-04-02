package com.example.discountManagementModule.repostiroy;

import com.example.discountManagementModule.models.CouponModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CouponStorageRepo extends JpaRepository<CouponModel, Long> {
}
