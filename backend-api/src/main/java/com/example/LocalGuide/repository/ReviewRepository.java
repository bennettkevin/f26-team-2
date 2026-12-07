package com.example.LocalGuide.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.LocalGuide.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findAllByCustomerIdOrderByReviewDateDescIdDesc(Long customerId);

    List<Review> findAllByGuideIdOrderByReviewDateDescIdDesc(Long guideId);

    List<Review> findAllByGuideTourIdOrderByReviewDateDescIdDesc(Long guideTourId);

    List<Review> findTop2ByGuideTourIdOrderByReviewDateDescIdDesc(Long guideTourId);

    long countByGuideTourId(Long guideTourId);

    List<Review> findByGuideTourId(Long guideTourId);
}
