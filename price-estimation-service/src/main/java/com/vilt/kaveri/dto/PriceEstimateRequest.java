package com.vilt.kaveri.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class PriceEstimateRequest {
    @NotBlank
    private String make;
    @NotBlank
    private String model;
    @NotNull
    @Min(1950)
    private Integer year;
    @NotNull
    @Min(0)
    private Integer mileage;
    private String condition;

    // getters and setters
    public String getMake() { return make; }
    public void setMake(String make) { this.make = make; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
    public Integer getMileage() { return mileage; }
    public void setMileage(Integer mileage) { this.mileage = mileage; }
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
}
