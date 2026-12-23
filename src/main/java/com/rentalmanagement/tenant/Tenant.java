package com.rentalmanagement.tenant;

import com.rentalmanagement.house.House;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tenant")
public class Tenant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "house_id", nullable = false)
    private House house;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(name = "phone_number", nullable = false, length = 30)
    private String phoneNumber;

    @Column(length = 320)
    private String email;

    private LocalDate dateOfBirth;

    @Column(name = "onboard_date", nullable = false)
    private LocalDate onboardDate;

    @Column(name = "agreement_expiry_date", nullable = false)
    private LocalDate agreementExpiryDate;

    @Column(name = "aadhar_document_url")
    private String aadharDocumentUrl;

    @Column(name = "agreement_document_url")
    private String agreementDocumentUrl;

    @Column(name = "emergency_contact_name")
    private String emergencyContactName;

    @Column(name = "emergency_contact_phone")
    private String emergencyContactPhone;

    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public LocalDate getOnboardDate() { return onboardDate; }
    public LocalDate getAgreementExpiryDate() { return agreementExpiryDate; }
    public String getAadharDocumentUrl() { return aadharDocumentUrl; }
    public String getAgreementDocumentUrl() { return agreementDocumentUrl; }
    public String getEmergencyContactName() { return emergencyContactName; }
    public String getEmergencyContactPhone() { return emergencyContactPhone; }
}
