package com.example.LocalGuide.dto;

import java.time.LocalDateTime;

import com.example.LocalGuide.entity.Booking;
import com.example.LocalGuide.entity.Customer;
import com.example.LocalGuide.entity.Guide;
import com.example.LocalGuide.entity.GuideTour;
import com.example.LocalGuide.entity.Timeslot;

public record bookingResponse(
        Long id,
        Boolean isAvailable,
        String location,
        Long customerId,
        String customerName,
        Long guideTourId,
        String guideTourName,
        Long guideId,
        String guideFName,
        Long timeslotId,
        LocalDateTime startTime,
        LocalDateTime endTime,
        Customer customer,
        Guide guide,
        GuideTour guideTour,
        Booking booking) {

    public static bookingResponse from(Booking booking) {
        Timeslot timeslot = booking.getTimeslot();
        return new bookingResponse(
                booking.getId(),
                timeslot == null ? null : timeslot.getIsAvailable(),
                booking.getLocation(),
                booking.getCustomer().getId(),
                booking.getCustomer().getFName(),
                booking.getGuideTour().getId(),
                booking.getGuideTour().getTourName(),
                booking.getGuideTour().getGuide().getId(),
                booking.getGuideTour().getGuide().getFName(),
                timeslot == null ? null : timeslot.getId(),
                timeslot == null ? null : timeslot.getStartTime(),
                timeslot == null ? null : timeslot.getEndTime(),
                booking.getCustomer(),
                booking.getGuideTour().getGuide(),
                booking.getGuideTour(),
                booking);
    }
}
