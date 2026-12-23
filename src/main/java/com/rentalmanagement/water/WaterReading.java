package com.rentalmanagement.water;

import com.rentalmanagement.house.House;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "water_reading")
public class WaterReading {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "house_id", nullable = false)
    private House house;

    @Column(name = "reading_month", nullable = false)
    private LocalDate readingMonth;

    @Column(name = "previous_reading", nullable = false, precision = 12, scale = 3)
    private BigDecimal previousReading;

    @Column(name = "current_reading", nullable = false, precision = 12, scale = 3)
    private BigDecimal currentReading;

    @Column(name = "units_consumed", insertable = false, updatable = false,
            precision = 12, scale = 3)
    private BigDecimal unitsConsumed;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Column(name = "reading_date", nullable = false)
    private LocalDate readingDate;

    public LocalDate getReadingMonth() { return readingMonth; }
    public BigDecimal getPreviousReading() { return previousReading; }
    public BigDecimal getCurrentReading() { return currentReading; }
    public BigDecimal getUnitsConsumed() { return unitsConsumed; }
    public BigDecimal getAmount() { return amount; }
    public LocalDate getReadingDate() { return readingDate; }
}
