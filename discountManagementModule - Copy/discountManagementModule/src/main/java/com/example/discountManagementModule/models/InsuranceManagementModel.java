package com.example.discountManagementModule.models;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "InsuranceProduct")
@Data
public class InsuranceManagementModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String nameOfInsurance;
    private String category;
    private int price;

    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate issuedAt;

    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate expiresAt;


}
