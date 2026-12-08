package com.example.LocalGuide.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.LocalGuide.dto.ReviewResponse;
import com.example.LocalGuide.dto.bookingResponse;
import com.example.LocalGuide.entity.Booking;
import com.example.LocalGuide.entity.Customer;
import com.example.LocalGuide.entity.Review;
import com.example.LocalGuide.entity.Timeslot;
import com.example.LocalGuide.repository.BookingRepository;
import com.example.LocalGuide.repository.ReviewRepository;
import com.example.LocalGuide.repository.TimeslotRepository;
import com.example.LocalGuide.repository.CustomerRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;


@Service
public class BookingService {
    
private final BookingRepository bookingRepository;
private final ReviewRepository reviewRepository;
private final TimeslotRepository timeslotRepository;
private final CustomerRepository customerRepository;

    public BookingService(BookingRepository bookingRepository, ReviewRepository reviewRepository, TimeslotRepository timeslotRepository, CustomerRepository customerRepository) {
        this.bookingRepository = bookingRepository;
        this.reviewRepository = reviewRepository;
        this.timeslotRepository = timeslotRepository;
        this.customerRepository = customerRepository;
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public List<Booking> searchBookings(String title, String location, String city, String state) {
        if (title != null && !title.isEmpty()) {
            return bookingRepository.findByTitleContainingIgnoreCase(title);
        } else if (city != null && !city.isEmpty() && state != null && !state.isEmpty()) {
            return bookingRepository.findByCityAndStateContainingIgnoreCase(city, state);
        } else if (city != null && !city.isEmpty()) {
            return bookingRepository.findByCityContainingIgnoreCase(city);
        } else if (state != null && !state.isEmpty()) {
            return bookingRepository.findByStateContainingIgnoreCase(state);
        } else if (location != null && !location.isEmpty()) {
            return bookingRepository.findByLocationContainingIgnoreCase(location); 
        }else {
            return bookingRepository.findAll();
        }
    }

     public Booking getBookingById(Long id) {
        return bookingRepository.findById(id).orElse(null);
    }

    public List<Booking> getBookingsById(Long id) {
        return bookingRepository.findAllByCustomerIdOrderByIdDesc(id);
    }

    public Booking createBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

    @Transactional 
    public bookingResponse createBookingResponse(Long timeslotId, bookingResponse response, Long customerId, HttpSession session) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found with id: " + customerId));
        Timeslot timeslot = timeslotRepository.findById(timeslotId)
                .orElseThrow(() -> new IllegalArgumentException("Timeslot not found with id: " + timeslotId));
        
    Booking booking = new Booking();
    booking.setCustomer(customer);       
    booking.setGuideTour(timeslot.getGuideTour());    
    booking.setGuide(timeslot.getGuideTour().getGuide());             
    booking.setBookingTime(timeslot.getStartTime());
    booking.setLocation(timeslot.getGuideTour().getTourCity());
    booking.setCity(timeslot.getGuideTour().getTourCity());
    booking.setState(timeslot.getGuideTour().getTourState());
    booking.setTitle(timeslot.getGuideTour().getTourName());
    booking.setTimeslot(timeslot.getId() != null ? timeslot : null);
    booking.setDescription(timeslot.getGuideTour().getTourDescription());
    timeslot.setIsAvailable(false);
        return bookingResponse.from(bookingRepository.save(booking));
    }

    public Booking updateBooking(Long id, Booking updatedBooking) {
        Booking existingBooking = bookingRepository.findById(id).orElse(null);
        if (existingBooking != null) {
            existingBooking.setCity(updatedBooking.getCity());
            existingBooking.setState(updatedBooking.getState());
            existingBooking.setLocation(updatedBooking.getLocation());
            existingBooking.setTitle(updatedBooking.getTitle());
            existingBooking.setDescription(updatedBooking.getDescription());
            return bookingRepository.save(existingBooking);
        }
        return null;
    }

    /* 
    @Transactional 
    public void deleteBooking(Long id) {
        Booking booking = bookingRepository.findById(id).orElse(null);
        if (booking != null) {
            Timeslot timeslot = booking.getTimeslot();
            if (timeslot != null) {
                timeslot.setIsAvailable(true);
                timeslotRepository.save(timeslot);
                booking.setTimeslot(null);
            }
            bookingRepository.deleteById(id);
        }
    } 
        */

    @Transactional 
    public void deleteBooking(Long id) {
        Booking booking = bookingRepository.findById(id).orElse(null);
        if (booking != null) {
            Timeslot timeslot = booking.getTimeslot();
            if (timeslot != null) {
                timeslot.setIsAvailable(true);
                timeslotRepository.save(timeslot);
                booking.setTimeslot(null);
            }
            Customer customer = booking.getCustomer();
            if (customer != null) {
                customer.getBookings().remove(booking);
                customerRepository.save(customer); 
            }
            bookingRepository.deleteById(id);
        }
    }

}
