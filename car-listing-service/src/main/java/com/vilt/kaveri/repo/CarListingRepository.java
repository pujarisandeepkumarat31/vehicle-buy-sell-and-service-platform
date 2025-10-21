package com.vilt.kaveri.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.vilt.kaveri.model.CarListing;

public interface CarListingRepository extends JpaRepository<CarListing, Long> {

    List<CarListing> findByActiveTrue();

    List<CarListing> findBySellerIdAndActiveTrue(Long sellerId);

    @Query("SELECT c FROM CarListing c WHERE c.active=true AND " +
           "( :make IS NULL OR LOWER(c.make) = LOWER(:make) ) AND " +
           "( :model IS NULL OR LOWER(c.model) = LOWER(:model) ) AND " +
           "( :year IS NULL OR c.year = :year )")
    List<CarListing> search(
        @Param("make") String make,
        @Param("model") String model,
        @Param("year") Integer year
    );

    @Query("SELECT c FROM CarListing c WHERE c.active=true AND c.estimatedPriceAvg BETWEEN :min AND :max")
    List<CarListing> findByEstimatedPriceBetween(@Param("min") double min, @Param("max") double max);
}
