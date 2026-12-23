package com.rentalmanagement.house;

import com.rentalmanagement.tenant.Tenant;
import com.rentalmanagement.water.WaterReading;
import java.math.BigDecimal;
import java.time.LocalDate;

public record HouseResponse(
        Long id,
        String houseNumber,
        String floor,
        String configuration,
        String occupancyStatus,
        boolean ownerOccupied,
        BigDecimal rent,
        BigDecimal securityDeposit,
        TenantResponse currentTenant,
        WaterBillResponse waterBill
) {
    public record TenantResponse(
            String name, String phoneNumber, String email, LocalDate dateOfBirth,
            LocalDate onboardDate, LocalDate agreementExpiryDate,
            String aadharDocumentUrl, String agreementDocumentUrl,
            String emergencyContactName, String emergencyContactPhone
    ) {
        static TenantResponse from(Tenant tenant) {
            return new TenantResponse(tenant.getName(), tenant.getPhoneNumber(),
                    tenant.getEmail(), tenant.getDateOfBirth(), tenant.getOnboardDate(),
                    tenant.getAgreementExpiryDate(), tenant.getAadharDocumentUrl(),
                    tenant.getAgreementDocumentUrl(), tenant.getEmergencyContactName(),
                    tenant.getEmergencyContactPhone());
        }
    }

    public record WaterBillResponse(
            LocalDate readingMonth, BigDecimal previousReading, BigDecimal currentReading,
            BigDecimal unitsConsumed, BigDecimal consumption, BigDecimal amount,
            LocalDate readingDate
    ) {
        static WaterBillResponse from(WaterReading reading) {
            return new WaterBillResponse(reading.getReadingMonth(),
                    reading.getPreviousReading(), reading.getCurrentReading(),
                    reading.getUnitsConsumed(), reading.getUnitsConsumed(),
                    reading.getAmount(), reading.getReadingDate());
        }
    }

    static HouseResponse summary(House house) {
        return new HouseResponse(house.getId(), house.getHouseNumber(),
                house.getFloor() == 0 ? "G" : String.valueOf(house.getFloor()),
                house.getConfiguration(), house.getOccupancyStatus(),
                house.isOwnerOccupied(), house.getRent(), house.getSecurityDeposit(),
                null, null);
    }

    static HouseResponse detail(House house, TenantResponse tenant,
                                WaterBillResponse waterBill) {
        return new HouseResponse(house.getId(), house.getHouseNumber(),
                house.getFloor() == 0 ? "G" : String.valueOf(house.getFloor()),
                house.getConfiguration(), house.getOccupancyStatus(),
                house.isOwnerOccupied(), house.getRent(), house.getSecurityDeposit(),
                tenant, waterBill);
    }
}
