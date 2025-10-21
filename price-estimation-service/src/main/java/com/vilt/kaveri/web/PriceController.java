package com.vilt.kaveri.web;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vilt.kaveri.dto.PriceEstimateRequest;
import com.vilt.kaveri.dto.PriceEstimateResponse;

@RestController
@RequestMapping("/price")
public class PriceController {

    @PostMapping("/estimate")
    public ResponseEntity<PriceEstimateResponse> estimate(@Validated @RequestBody PriceEstimateRequest req) {
        // Simple estimation formula: base price by year, depreciation by mileage, condition factor.
        double base = 5000.0 + (Math.max(0, req.getYear() - 2000) * 150);
        double mileagePenalty = (req.getMileage() / 10000.0) * 250;
        double conditionFactor = 1.0;
        if (req.getCondition() != null) {
            switch (req.getCondition().toLowerCase()) {
                case "excellent": conditionFactor = 1.1; break;
                case "good": conditionFactor = 1.0; break;
                case "fair": conditionFactor = 0.9; break;
                case "poor": conditionFactor = 0.8; break;
            }
        }
        double estimate = (base - mileagePenalty) * conditionFactor;
        if (estimate < 1000) estimate = 1000; // floor

        double min = estimate * 0.9 * 83;
        double max = estimate * 1.1 * 83;
        double avg = estimate * 83;

        return ResponseEntity.ok(new PriceEstimateResponse(min, max, avg));
    }

    @PostMapping("/estimate/recalculate/{id}")
    public ResponseEntity<String> recalc(@PathVariable Long id) {
        // In a real system you'd log this or re-run a pipeline.
        return ResponseEntity.ok("Recalculation requested for listing " + id);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("OK");
    }
}
