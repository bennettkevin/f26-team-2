package com.example.LocalGuide.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.LocalGuide.dto.ReviewResponse;
import com.example.LocalGuide.entity.Booking;
import com.example.LocalGuide.entity.GuideTour;
import com.example.LocalGuide.entity.Review;
import com.example.LocalGuide.repository.BookingRepository;
import com.example.LocalGuide.repository.ReviewRepository;
import com.example.LocalGuide.repository.GuideTourRepository;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final BookingRepository bookingRepository;
    private final GuideTourRepository guideTourRepository;

    public ReviewService(ReviewRepository reviewRepository, BookingRepository bookingRepository, GuideTourRepository guideTourRepository) {
        this.reviewRepository = reviewRepository;
        this.bookingRepository = bookingRepository;
        this.guideTourRepository = guideTourRepository;
    }

    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    public List<Review> searchReviews(Long guideTourId) {
        if (guideTourId != null) {
            return reviewRepository.findByGuideTourId(guideTourId);
        }
        else {
            return reviewRepository.findAll();
        }
    }

    public List<Review> getReviewByGuideId(Long guideId) {
        return reviewRepository.findAllByGuideIdOrderByReviewDateDescIdDesc(guideId);
    }

    public List<Review> getReviewByGuideTourId(Long guideTourId) {
        return reviewRepository.findByGuideTourId(guideTourId);
    }

    public List<Review> getRecentReviewsByGuideTourId(Long guideTourId) {
        return reviewRepository.findTop2ByGuideTourIdOrderByReviewDateDescIdDesc(guideTourId);
    }

    public List<Review> getAllReviewsByGuideTourId(Long guideTourId) {
        return reviewRepository.findAllByGuideTourIdOrderByReviewDateDescIdDesc(guideTourId);
    }

    public long countReviewsByGuideTourId(Long guideTourId) {
        return reviewRepository.countByGuideTourId(guideTourId);
    }

    public Review replyToReview(Long reviewId, String replyText) {
        Review review = reviewRepository.findById(reviewId).orElse(null);
        if (review != null) {
            review.setReplyText(replyText);
            return reviewRepository.save(review);
        }
        return null;
    }

    public Review getReviewById(Long id) {
        return reviewRepository.findById(id).orElse(null);
    }

    public Review createReview(Review review) {
        return reviewRepository.save(review);
    }


    public ReviewResponse createReviewResponse(Long bookingId, ReviewResponse response) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found with id: " + bookingId));
        
        Review review = new Review();
        review.setBooking(booking);
        review.setCustomer(booking.getCustomer());
        review.setGuide(booking.getGuide());
        review.setComments(response.comments());
        review.setReviewDate(LocalDateTime.now());
        review.setGuideTour(booking.getGuideTour());
        booking.setReview(review);
        return ReviewResponse.from(reviewRepository.save(review));
    }

    public Review updateReview(Long id, Review updatedReview) {
        Review existingReview = reviewRepository.findById(id).orElse(null);
        if (existingReview != null) {
            existingReview.setComments(updatedReview.getComments());
            existingReview.setReplyText(updatedReview.getReplyText());
            existingReview.setReviewDate(updatedReview.getReviewDate());
            existingReview.setGuide(updatedReview.getGuide());
            return reviewRepository.save(existingReview);
        }
        return null;
    }

    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }
    
}
