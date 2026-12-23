package com.rentalmanagement.water;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface WaterReadingRepository extends JpaRepository<WaterReading, Long> {
    Optional<WaterReading> findTopByHouseIdOrderByReadingDateDescIdDesc(Long houseId);
}
