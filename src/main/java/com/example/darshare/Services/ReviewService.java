package com.example.darshare.Services;

import com.example.darshare.DTO.ReviewDTO;
import com.example.darshare.Entities.Offer;
import com.example.darshare.Entities.Review;
import com.example.darshare.Entities.User;
import com.example.darshare.Repositories.OfferRepository;
import com.example.darshare.Repositories.ReviewRepository;
import com.example.darshare.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {
    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OfferRepository offerRepository;

    public Review createReview(Review review) {
        return reviewRepository.save(review);
    }
    public Review createReview(ReviewDTO review) {
        Review newReview = new Review();
        User reviewer = userRepository.findById(review.reviewerId()).orElse(null);
        Offer offer = offerRepository.findById(review.offerId()).orElse(null);
        newReview.setContent(review.content());
        newReview.setRating(review.rating());
        newReview.setReviewer(reviewer);
        newReview.setOffer(offer);
        return reviewRepository.save(newReview);
    }

    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }

    public List<Review> findByOfferId(Long offerId) {
        return reviewRepository.findByOfferOfferId(offerId);
    }

    public Review updateReview(Review review) {
        return reviewRepository.save(review);
    }
}
