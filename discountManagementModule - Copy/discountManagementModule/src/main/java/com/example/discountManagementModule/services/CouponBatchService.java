package com.example.discountManagementModule.services;

import com.example.discountManagementModule.models.CouponBatchModel;
import com.example.discountManagementModule.models.CouponModel;
import com.example.discountManagementModule.repostiroy.CouponBatchRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.time.LocalDateTime;

@Service
public class CouponBatchService {

    @Autowired
    CouponBatchRepo couponManagementRepo;


    public void issueCoupon(CouponBatchModel couponBatchModel){
        int batchSize = couponBatchModel.getBatchSize();
        for(int i = 0; i < batchSize; i++){
          String code = couponCodeGenerator();


            CouponModel coupon = new CouponModel();
            coupon.setCode(code);
            coupon.setClaimed(false);
            coupon.setCouponBatch(couponBatchModel);

            couponBatchModel.getCoupons().add(coupon);
        }

        couponManagementRepo.save(couponBatchModel);
        }





//    Random Coupon code generator

    public String couponCodeGenerator(){
        LocalDateTime time = LocalDateTime.now();
        String date = time.getMinute() + "" +
                        time.getSecond() + "" +
                        time.getYear();


            String random = UUID.randomUUID()
                    .toString()
                    .replace("-","")
                    .substring(0,5)
                    + date;
            return random;



    }

}
