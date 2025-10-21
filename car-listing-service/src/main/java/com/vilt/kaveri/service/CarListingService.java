package com.vilt.kaveri.service;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vilt.kaveri.dto.ListingRequest;
import com.vilt.kaveri.dto.PriceEstimateDTO;
import com.vilt.kaveri.exception.ResourceNotFoundException;
import com.vilt.kaveri.model.CarListing;
import com.vilt.kaveri.repo.CarListingRepository;

@Service
public class CarListingService {

    private final CarListingRepository repo;
    private final PriceClient priceClient;

    public CarListingService(CarListingRepository repo, PriceClient priceClient) {
        this.repo = repo;
        this.priceClient = priceClient;
    }

    // 🔹 GET all active listings
    public List<CarListing> listAllActive() {
        return repo.findByActiveTrue();
    }

    // 🔹 CREATE listing
    public CarListing create(ListingRequest req) {
        PriceEstimateDTO estimate = callEstimator(req);

        CarListing c = new CarListing();
        c.setSellerId(req.getSellerId());
        c.setMake(req.getMake());
        c.setModel(req.getModel());
        c.setYear(req.getYear());
        c.setMileage(req.getMileage());
        c.setConditionLabel(req.getConditionLabel());
        c.setStatus(req.getStatus() == null ? "ACTIVE" : req.getStatus());
        c.setEstimatedPriceMin(estimate.getMinPrice());
        c.setEstimatedPriceMax(estimate.getMaxPrice());
        c.setEstimatedPriceAvg(estimate.getAvgPrice());
        c.setActive(true);
        c.setCreatedAt(Instant.now());
        c.setUpdatedAt(Instant.now());
        return repo.save(c);
    }

    // 🔹 UPDATE listing (throws if not found)
    @Transactional
    public CarListing update(Long id, ListingRequest req) {
        CarListing existing = repo.findById(id)
            .filter(CarListing::getActive)
            .orElseThrow(() -> new ResourceNotFoundException("Car listing not found with id " + id));

        existing.setSellerId(req.getSellerId());
        existing.setMake(req.getMake());
        existing.setModel(req.getModel());
        existing.setYear(req.getYear());
        existing.setMileage(req.getMileage());
        existing.setConditionLabel(req.getConditionLabel());
        existing.setStatus(req.getStatus() == null ? existing.getStatus() : req.getStatus());

        // 🔹 Recalculate estimated price
        PriceEstimateDTO estimate = callEstimator(req);
        existing.setEstimatedPriceMin(estimate.getMinPrice());
        existing.setEstimatedPriceMax(estimate.getMaxPrice());
        existing.setEstimatedPriceAvg(estimate.getAvgPrice());
        existing.setUpdatedAt(Instant.now());

        return repo.save(existing);
    }

    // 🔹 SOFT DELETE listing (throws if not found)
    @Transactional
    public void softDelete(Long id) {
        CarListing existing = repo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Car listing not found with id " + id));

        existing.setActive(false);
        existing.setUpdatedAt(Instant.now());
        repo.save(existing);
    }

    // 🔹 GET by ID (throws if not found)
    public CarListing byIdOrThrow(Long id) {
        return repo.findById(id)
            .filter(CarListing::getActive)
            .orElseThrow(() -> new ResourceNotFoundException("Car listing not found with id " + id));
    }

    // 🔹 SEARCH
    public List<CarListing> search(String make, String model, Integer year) {
        return repo.search(make, model, year);
    }

    // 🔹 GET by Seller ID
    public List<CarListing> bySeller(Long sellerId) {
        return repo.findBySellerIdAndActiveTrue(sellerId);
    }

    // 🔹 FILTER by price
    public List<CarListing> filterByPrice(double min, double max) {
        return repo.findByEstimatedPriceBetween(min, max);
    }

    // 🔹 DEBUG: raw listings
    public List<CarListing> findAllRaw() {
        return repo.findAll();
    }

    // 🔹 Helper: call Price Estimation microservice via Feign
    private PriceEstimateDTO callEstimator(ListingRequest req) {
        Map<String, Object> body = new HashMap<>();
        body.put("make", req.getMake());
        body.put("model", req.getModel());
        body.put("year", req.getYear());
        body.put("mileage", req.getMileage());
        body.put("condition", req.getConditionLabel());
        return priceClient.estimate(body);
    }
}
