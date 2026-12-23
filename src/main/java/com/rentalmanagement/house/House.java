package com.rentalmanagement.house;

import com.rentalmanagement.owner.Owner;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "house", uniqueConstraints = @UniqueConstraint(
        name = "uq_house_owner_number", columnNames = {"owner_id", "house_number"}))
public class House {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "owner_id", nullable = false)
    private Owner owner;

    @Column(name = "house_number", nullable = false, length = 50)
    private String houseNumber;

    @Column(nullable = false)
    private Integer floor;

    @Column(nullable = false, length = 20)
    private String configuration;

    @Column(name = "occupancy_status", nullable = false, length = 20)
    private String occupancyStatus;

    @Column(name = "owner_occupied", nullable = false)
    private boolean ownerOccupied;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal rent;

    @Column(name = "security_deposit", nullable = false, precision = 12, scale = 2)
    private BigDecimal securityDeposit;

    public Long getId() { return id; }
    public String getHouseNumber() { return houseNumber; }
    public Integer getFloor() { return floor; }
    public String getConfiguration() { return configuration; }
    public String getOccupancyStatus() { return occupancyStatus; }
    public boolean isOwnerOccupied() { return ownerOccupied; }
    public BigDecimal getRent() { return rent; }
    public BigDecimal getSecurityDeposit() { return securityDeposit; }
}
