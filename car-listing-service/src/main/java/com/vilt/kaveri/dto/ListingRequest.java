package com.vilt.kaveri.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ListingRequest {
    @NotNull private Long sellerId;
    @NotBlank private String make;
    @NotBlank private String model;
    @NotNull @Min(1950) private Integer year;
    @NotNull @Min(0) private Integer mileage;
    private String conditionLabel;
    private String status;

    // getters and setters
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
}
