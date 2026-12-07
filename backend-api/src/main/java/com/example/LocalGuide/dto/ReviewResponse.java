package com.example.LocalGuide.dto;

import com.example.LocalGuide.entity.Review;
import com.example.LocalGuide.entity.Customer;
import com.example.LocalGuide.entity.Guide;
import com.example.LocalGuide.entity.GuideTour;
import com.example.LocalGuide.entity.Booking;
import java.time.LocalDateTime;

public record ReviewResponse (

        Long id,
        Long bookingId,
        String comments,
        String replyText,
        LocalDateTime reviewDate,
        Customer customer,
        Guide guide,
        GuideTour guideTour,
        Booking booking){
            

    public static ReviewResponse from(Review review) {
        return new ReviewResponse(review.getId(), review.getBooking().getId(), review.getComments(), review.getReplyText(), review.getReviewDate(),
                review.getCustomer(), review.getGuide(), review.getGuideTour(), review.getBooking());
    }
}

    

