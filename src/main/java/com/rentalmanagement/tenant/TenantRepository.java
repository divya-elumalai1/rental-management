package com.rentalmanagement.tenant;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.Optional;

public interface TenantRepository extends JpaRepository<Tenant, Long> {
    @Query("""
        select t from Tenant t
        where t.house.id = :houseId
          and :today between t.onboardDate and t.agreementExpiryDate
        order by t.onboardDate desc, t.id desc
        """)
    Optional<Tenant> findCurrentByHouseId(@Param("houseId") Long houseId,
                                          @Param("today") LocalDate today);
}
