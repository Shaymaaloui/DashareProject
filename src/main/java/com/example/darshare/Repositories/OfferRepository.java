package com.example.darshare.Repositories;

import com.example.darshare.Entities.Offer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OfferRepository extends JpaRepository<Offer, Long> {
    List<Offer> findByLocation(String location);
    List<Offer> findByPriceBetween(Double minPrice, Double maxPrice);

    List<Offer> findByPropertyOwnerUserId(Long userId);

    @Query("SELECT o FROM Offer o WHERE " +
            "LOWER(o.title) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(o.description) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(o.location) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Offer> searchOffers(@Param("searchTerm") String searchTerm);
}
