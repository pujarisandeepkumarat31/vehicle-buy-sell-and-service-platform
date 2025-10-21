package com.vilt.kaveri.model;

import java.time.Instant;

import jakarta.persistence.*;

@Entity
@Table(name = "car_listings")
public class CarListing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long sellerId;
    private String make;
    private String model;
    private Integer year;
    private Integer mileage;
    private String conditionLabel;
    private String status; // e.g., ACTIVE, SOLD

    private Double estimatedPriceMin;
    private Double estimatedPriceMax;
    private Double estimatedPriceAvg;

    private Boolean active = true;

    private Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = Instant.now();
    }

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getSellerId() { return sellerId; }
    public void setSellerId(Long sellerId) { this.sellerId = sellerId; }
    public String getMake() { return make; }
    public void setMake(String make) { this.make = make; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
    public Integer getMileage() { return mileage; }
    public void setMileage(Integer mileage) { this.mileage = mileage; }
    public String getConditionLabel() { return conditionLabel; }
    public void setConditionLabel(String conditionLabel) { this.conditionLabel = conditionLabel; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Double getEstimatedPriceMin() { return estimatedPriceMin; }
    public void setEstimatedPriceMin(Double estimatedPriceMin) { this.estimatedPriceMin = estimatedPriceMin; }
    public Double getEstimatedPriceMax() { return estimatedPriceMax; }
    public void setEstimatedPriceMax(Double estimatedPriceMax) { this.estimatedPriceMax = estimatedPriceMax; }
    public Double getEstimatedPriceAvg() { return estimatedPriceAvg; }
    public void setEstimatedPriceAvg(Double estimatedPriceAvg) { this.estimatedPriceAvg = estimatedPriceAvg; }
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
