package com.rentalmanagement.house;

import com.rentalmanagement.tenant.TenantRepository;
import com.rentalmanagement.water.WaterReadingRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class HouseService {
    private final HouseRepository houseRepository;
    private final TenantRepository tenantRepository;
    private final WaterReadingRepository waterReadingRepository;

    public HouseService(HouseRepository houseRepository,
                        TenantRepository tenantRepository,
                        WaterReadingRepository waterReadingRepository) {
        this.houseRepository = houseRepository;
        this.tenantRepository = tenantRepository;
        this.waterReadingRepository = waterReadingRepository;
    }

    public List<HouseResponse> findAll() {
        return houseRepository.findAll().stream()
                .map(HouseResponse::summary)
                .toList();
    }

    public HouseResponse findById(Long id) {
        House house = houseRepository.findById(id)
                .orElseThrow(() -> new HouseNotFoundException(id));
        var tenant = tenantRepository.findCurrentByHouseId(id, LocalDate.now())
                .map(HouseResponse.TenantResponse::from)
                .orElse(null);
        var water = waterReadingRepository.findTopByHouseIdOrderByReadingDateDescIdDesc(id)
                .map(HouseResponse.WaterBillResponse::from)
                .orElse(null);
        return HouseResponse.detail(house, tenant, water);
    }
}
