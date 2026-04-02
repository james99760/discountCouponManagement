package com.example.discountManagementModule.repostiroy;

import com.example.discountManagementModule.models.InsuranceManagementModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceManagementRepo extends JpaRepository<InsuranceManagementModel, Long> {
}
