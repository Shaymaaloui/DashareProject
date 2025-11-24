package com.example.darshare.Controllers;

import com.example.darshare.DTO.OfferDTO;
import com.example.darshare.Entities.Offer;
import com.example.darshare.Services.OfferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/offers")
@CrossOrigin(origins = "*")
public class OfferController {

    @Autowired
    private OfferService offerService;

    @PostMapping
    public ResponseEntity<OfferDTO> createOffer(@RequestBody OfferDTO offerDTO) {
        // Call the service to create the offer using the DTO
        Offer createdOffer = null;
        try {
            createdOffer = offerService.createOffer(offerDTO);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
        OfferDTO createdOfferDTO = new OfferDTO(
                createdOffer.getOfferId(),
                createdOffer.getTitle(),
                createdOffer.getDescription(),
                createdOffer.getLocation(),
                createdOffer.getPrice(),
                createdOffer.isAvailabilityStatus(),
                createdOffer.getPropertyOwner().getUserId()
        );
        return ResponseEntity.ok(createdOfferDTO);
    }

    @GetMapping("/{offerId}")
    public ResponseEntity<Offer> getAllOffers(@PathVariable Long offerId) {
        Offer offer =  offerService.findOfferById(offerId);
        return ResponseEntity.ok(offer);
    }

    @GetMapping
    public ResponseEntity<List<OfferDTO>> getAllOffers() {
        // Fetch all offers and map them to DTOs
        List<OfferDTO> offerDTOs = offerService.findAllOffers().stream()
                .map(offer -> new OfferDTO(
                        offer.getOfferId(),
                        offer.getTitle(),
                        offer.getDescription(),
                        offer.getLocation(),
                        offer.getPrice(),
                        offer.isAvailabilityStatus(),
                        offer.getPropertyOwner().getUserId()
                ))
                .toList();
        return ResponseEntity.ok(offerDTOs);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OfferDTO>> getOffersByUser(@PathVariable Long userId) {
        List<OfferDTO> userOffers = offerService.findOffersByUser(userId).stream()
                .map(offer -> new OfferDTO(
                        offer.getOfferId(),
                        offer.getTitle(),
                        offer.getDescription(),
                        offer.getLocation(),
                        offer.getPrice(),
                        offer.isAvailabilityStatus(),
                        offer.getPropertyOwner().getUserId()
                ))
                .toList();
        return ResponseEntity.ok(userOffers);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOffer(@PathVariable Long id) {
        offerService.deleteOffer(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{offerId}")
    public ResponseEntity<OfferDTO> updateOffer(@PathVariable Long offerId,@RequestBody OfferDTO offerDTO) {
        try {
            offerService.updateOffer(offerId,offerDTO);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(offerDTO);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Offer>> searchOffers(@RequestParam("query") String query) {
        List<Offer> offers = offerService.searchOffers(query);
        return ResponseEntity.ok(offers);
    }
}
