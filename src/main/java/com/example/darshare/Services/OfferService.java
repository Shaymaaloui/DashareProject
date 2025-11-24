package com.example.darshare.Services;

import com.example.darshare.DTO.OfferDTO;
import com.example.darshare.Entities.Offer;
import com.example.darshare.Entities.User;
import com.example.darshare.Repositories.OfferRepository;
import com.example.darshare.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class OfferService {
    @Autowired
    private OfferRepository offerRepository;

    @Autowired
    private UserRepository userRepository;


    public Offer findOfferById(Long offerId){
        return offerRepository.findById(offerId).orElse(null);
    }
    public Offer createOffer(Offer offer) {
        return offerRepository.save(offer);
    }

    public Offer createOffer(OfferDTO offerDTO) throws Exception {
        User propertyOwner = userRepository.findById(offerDTO.propertyOwnerId())
                .orElseThrow(() -> new Exception("Property owner not found"));
        Offer offer = new Offer();
        offer.setTitle(offerDTO.title());
        offer.setDescription(offerDTO.description());
        offer.setLocation(offerDTO.location());
        offer.setPrice(offerDTO.price());
        offer.setAvailabilityStatus(offerDTO.availabilityStatus());
        offer.setPropertyOwner(propertyOwner);

        return offerRepository.save(offer);
    }
    public List<Offer> findAllOffers() {
        return offerRepository.findAll();
    }

    public void deleteOffer(Long id) {
        offerRepository.deleteById(id);
    }

    public List<Offer> findOffersByUser(Long userId) {
        return offerRepository.findByPropertyOwnerUserId(userId);
    }

    public Offer updateOffer(Long offerId, OfferDTO offerDTO) throws Exception {

        Offer offer = offerRepository.findById(offerId).orElse(new Offer());
        offer.setTitle(offerDTO.title());
        offer.setDescription(offerDTO.description());
        offer.setLocation(offerDTO.location());
        offer.setPrice(offerDTO.price());
        offer.setAvailabilityStatus(offerDTO.availabilityStatus());

        return offerRepository.save(offer);
    }
    public List<Offer> searchOffers(String searchTerm) {
        return offerRepository.searchOffers(searchTerm);
    }
}
