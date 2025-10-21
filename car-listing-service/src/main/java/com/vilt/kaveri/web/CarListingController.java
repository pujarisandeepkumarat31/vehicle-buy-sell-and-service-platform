package com.vilt.kaveri.web;

import java.util.Collections;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.vilt.kaveri.dto.ListingRequest;
import com.vilt.kaveri.model.CarListing;
import com.vilt.kaveri.service.CarListingService;

@RestController
@RequestMapping("/cars")
public class CarListingController {

    private final CarListingService service;

    public CarListingController(CarListingService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping("/listing")
    public ResponseEntity<CarListing> create(@Validated @RequestBody ListingRequest req) {
        return ResponseEntity.ok(service.create(req));
    }

    // UPDATE
    @PutMapping("/listing/{id}")
    public ResponseEntity<CarListing> update(@PathVariable Long id, @Validated @RequestBody ListingRequest req) {
        CarListing updated = service.update(id, req);
        return ResponseEntity.ok(updated);
    }

    // DELETE (soft delete)
    @DeleteMapping("/listing/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.softDelete(id); // throws exception if not found
        return ResponseEntity.noContent().build();
    }

    // GET ALL (supports both /listing and /listings)
    @GetMapping({"/listing", "/listings"})
    public ResponseEntity<List<CarListing>> listAll(
            @RequestParam(required = false) String make,
            @RequestParam(required = false) String model,
            @RequestParam(required = false) Integer year
    ) {
        try {
            if (make != null || model != null || year != null) {
                return ResponseEntity.ok(service.search(make, model, year));
            }
            return ResponseEntity.ok(service.listAllActive());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(Collections.emptyList());
        }
    }

    // GET BY ID
    @GetMapping("/listing/{id}")
    public ResponseEntity<CarListing> byId(@PathVariable Long id) {
        CarListing c = service.byIdOrThrow(id); // throws exception if not found
        return ResponseEntity.ok(c);
    }

    // FILTER BY PRICE RANGE
    @GetMapping("/listings/filter")
    public ResponseEntity<List<CarListing>> filterByPrice(
            @RequestParam double min,
            @RequestParam double max
    ) {
        return ResponseEntity.ok(service.filterByPrice(min, max));
    }

    // GET BY SELLER
    @GetMapping("/listings/seller/{sellerId}")
    public ResponseEntity<List<CarListing>> bySeller(@PathVariable Long sellerId) {
        return ResponseEntity.ok(service.bySeller(sellerId));
    }

    // DEBUG endpoint: returns all rows without filters (to isolate repository issues)
    @GetMapping("/debug/all")
    public List<CarListing> debugAll() {
        return service.findAllRaw();
    }
}
